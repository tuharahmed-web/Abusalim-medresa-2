package com.example.certificate

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.graphics.Typeface
import android.net.Uri
import android.os.Build
import androidx.core.content.res.ResourcesCompat
import com.example.R

class CertificateTypefaces(
    val ethiopicRegular: Typeface,
    val ethiopicBold: Typeface,
    val amiriRegular: Typeface,
    val amiriBold: Typeface,
    val arabicRegular: Typeface,
    val arabicBold: Typeface,
    val latinRegular: Typeface,
    val latinBold: Typeface,
) {
    companion object {
        fun load(context: Context): CertificateTypefaces {
            val eth = ResourcesCompat.getFont(context, R.font.noto_sans_ethiopic) ?: Typeface.DEFAULT
            val amiri = ResourcesCompat.getFont(context, R.font.amiri) ?: Typeface.SERIF
            val arabic = ResourcesCompat.getFont(context, R.font.noto_naskh_arabic) ?: amiri
            val latin = ResourcesCompat.getFont(context, R.font.plus_jakarta_sans) ?: Typeface.SANS_SERIF
            return CertificateTypefaces(
                ethiopicRegular = Typeface.create(eth, Typeface.NORMAL),
                ethiopicBold = Typeface.create(eth, Typeface.BOLD),
                amiriRegular = Typeface.create(amiri, Typeface.NORMAL),
                amiriBold = Typeface.create(amiri, Typeface.BOLD),
                arabicRegular = Typeface.create(arabic, Typeface.NORMAL),
                arabicBold = Typeface.create(arabic, Typeface.BOLD),
                latinRegular = Typeface.create(latin, Typeface.NORMAL),
                latinBold = Typeface.create(latin, Typeface.BOLD),
            )
        }
    }
}

object CertificateBitmapLoader {
    fun decodeScaledBitmap(context: Context, uri: Uri, maxDim: Int = 512): Bitmap? {
        return runCatching {
            val raw = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val source = ImageDecoder.createSource(context.contentResolver, uri)
                ImageDecoder.decodeBitmap(source) { decoder, info, _ ->
                    val w = info.size.width
                    val h = info.size.height
                    val longest = maxOf(w, h)
                    if (longest > maxDim) {
                        val scale = maxDim.toFloat() / longest.toFloat()
                        decoder.setTargetSize(
                            (w * scale).toInt().coerceAtLeast(1),
                            (h * scale).toInt().coerceAtLeast(1),
                        )
                    }
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                    decoder.isMutableRequired = false
                }
            } else {
                val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                context.contentResolver.openInputStream(uri)?.use {
                    BitmapFactory.decodeStream(it, null, bounds)
                }
                var sampleSize = 1
                while (maxOf(bounds.outWidth, bounds.outHeight) / sampleSize > maxDim * 2) {
                    sampleSize *= 2
                }
                val opts = BitmapFactory.Options().apply {
                    inSampleSize = sampleSize
                    inPreferredConfig = Bitmap.Config.ARGB_8888
                }
                context.contentResolver.openInputStream(uri)?.use {
                    BitmapFactory.decodeStream(it, null, opts)
                }
            }
            raw?.let {
                if (it.config == Bitmap.Config.HARDWARE) {
                    it.copy(Bitmap.Config.ARGB_8888, false)
                } else {
                    it
                }
            }
        }.getOrNull()
    }
}
