package com.example.certificate

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.CancellationSignal
import android.os.Environment
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import android.provider.MediaStore
import androidx.core.content.FileProvider
import com.example.R
import com.example.data.CertificateData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object CertificateExporter {

    // Exact A4 landscape in PostScript points (1/72 inch): 297mm × 210mm
    private const val A4_WIDTH_PT = 842
    private const val A4_HEIGHT_PT = 595

    // High-resolution PNG export (2× virtual canvas = 2320 × 1640)
    private const val PNG_WIDTH = 2320
    private const val PNG_HEIGHT = 1640

    private fun certificatesDir(context: Context): File {
        return File(context.cacheDir, "certificates").apply { mkdirs() }
    }

    suspend fun exportPdfAndShare(
        context: Context,
        data: CertificateData,
        fonts: CertificateTypefaces,
    ): Result<Uri> = withContext(Dispatchers.IO) {
        runCatching {
            val customLogo = data.customLogoUri?.let { CertificateBitmapLoader.decodeScaledBitmap(context, it, 640) }
            val customStamp = data.customStampUri?.let { CertificateBitmapLoader.decodeScaledBitmap(context, it, 640) }

            val pdf = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(A4_WIDTH_PT, A4_HEIGHT_PT, 1).create()
            val page = pdf.startPage(pageInfo)

            val scaleX = A4_WIDTH_PT / CertificateRenderer.VIRTUAL_WIDTH
            val scaleY = A4_HEIGHT_PT / CertificateRenderer.VIRTUAL_HEIGHT
            page.canvas.save()
            page.canvas.scale(scaleX, scaleY)
            CertificateRenderer.render(page.canvas, data, fonts, customLogo, customStamp)
            page.canvas.restore()
            pdf.finishPage(page)

            val file = File(certificatesDir(context), "${data.fileBaseName}.pdf")
            FileOutputStream(file).use { out ->
                pdf.writeTo(out)
            }
            pdf.close()

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file,
            )

            withContext(Dispatchers.Main) {
                val share = Intent(Intent.ACTION_SEND).apply {
                    type = "application/pdf"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.share_subject))
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                context.startActivity(Intent.createChooser(share, context.getString(R.string.btn_export_pdf)))
            }
            uri
        }
    }

    suspend fun exportPngToGallery(
        context: Context,
        data: CertificateData,
        fonts: CertificateTypefaces,
    ): Result<Uri> = withContext(Dispatchers.IO) {
        runCatching {
            val customLogo = data.customLogoUri?.let { CertificateBitmapLoader.decodeScaledBitmap(context, it, 640) }
            val customStamp = data.customStampUri?.let { CertificateBitmapLoader.decodeScaledBitmap(context, it, 640) }

            val bitmap = Bitmap.createBitmap(PNG_WIDTH, PNG_HEIGHT, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            canvas.scale(
                PNG_WIDTH / CertificateRenderer.VIRTUAL_WIDTH,
                PNG_HEIGHT / CertificateRenderer.VIRTUAL_HEIGHT,
            )
            CertificateRenderer.render(canvas, data, fonts, customLogo, customStamp)

            val fileName = "${data.fileBaseName}_${System.currentTimeMillis()}.png"

            val uri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val values = ContentValues().apply {
                    put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                    put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                    put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/Abusalim")
                    put(MediaStore.Images.Media.IS_PENDING, 1)
                }
                val resolver = context.contentResolver
                val itemUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
                    ?: error("Could not create MediaStore image entry")
                resolver.openOutputStream(itemUri)?.use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                }
                values.clear()
                values.put(MediaStore.Images.Media.IS_PENDING, 0)
                resolver.update(itemUri, values, null, null)
                itemUri
            } else {
                val file = File(certificatesDir(context), fileName)
                FileOutputStream(file).use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                }
                val shareUri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    file,
                )
                withContext(Dispatchers.Main) {
                    val share = Intent(Intent.ACTION_SEND).apply {
                        type = "image/png"
                        putExtra(Intent.EXTRA_STREAM, shareUri)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    context.startActivity(Intent.createChooser(share, context.getString(R.string.btn_export_png)))
                }
                shareUri
            }

            bitmap.recycle()
            uri
        }
    }

    fun printCertificate(
        context: Context,
        data: CertificateData,
        fonts: CertificateTypefaces,
    ) {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager ?: return
        val jobName = context.getString(R.string.print_job_name, data.studentEn.ifBlank { data.studentAm.ifBlank { "Student" } })
        val customLogo = data.customLogoUri?.let { CertificateBitmapLoader.decodeScaledBitmap(context, it, 640) }
        val customStamp = data.customStampUri?.let { CertificateBitmapLoader.decodeScaledBitmap(context, it, 640) }

        val attributes = PrintAttributes.Builder()
            .setMediaSize(PrintAttributes.MediaSize.ISO_A4.asLandscape())
            .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
            .setColorMode(PrintAttributes.COLOR_MODE_COLOR)
            .build()

        printManager.print(
            jobName,
            object : PrintDocumentAdapter() {
                private var pdfDocument: PdfDocument? = null

                override fun onLayout(
                    oldAttributes: PrintAttributes?,
                    newAttributes: PrintAttributes,
                    cancellationSignal: CancellationSignal?,
                    callback: LayoutResultCallback,
                    extras: Bundle?,
                ) {
                    if (cancellationSignal?.isCanceled == true) {
                        callback.onLayoutCancelled()
                        return
                    }
                    pdfDocument = PdfDocument()
                    val info = PrintDocumentInfo.Builder("${data.fileBaseName}.pdf")
                        .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                        .setPageCount(1)
                        .build()
                    callback.onLayoutFinished(info, true)
                }

                override fun onWrite(
                    pages: Array<out PageRange>?,
                    destination: ParcelFileDescriptor,
                    cancellationSignal: CancellationSignal?,
                    callback: WriteResultCallback,
                ) {
                    val doc = pdfDocument ?: PdfDocument().also { pdfDocument = it }
                    val pageInfo = PdfDocument.PageInfo.Builder(A4_WIDTH_PT, A4_HEIGHT_PT, 1).create()
                    val page = doc.startPage(pageInfo)
                    page.canvas.save()
                    page.canvas.scale(
                        A4_WIDTH_PT / CertificateRenderer.VIRTUAL_WIDTH,
                        A4_HEIGHT_PT / CertificateRenderer.VIRTUAL_HEIGHT,
                    )
                    CertificateRenderer.render(page.canvas, data, fonts, customLogo, customStamp)
                    page.canvas.restore()
                    doc.finishPage(page)

                    try {
                        FileOutputStream(destination.fileDescriptor).use { out ->
                            doc.writeTo(out)
                        }
                        callback.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
                    } catch (e: Exception) {
                        callback.onWriteFailed(e.message)
                    } finally {
                        doc.close()
                        pdfDocument = null
                    }
                }
            },
            attributes,
        )
    }
}
