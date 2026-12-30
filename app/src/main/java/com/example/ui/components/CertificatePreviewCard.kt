package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.certificate.CertificateBitmapLoader
import com.example.certificate.CertificateRenderer
import com.example.certificate.CertificateTypefaces
import com.example.data.CertificateData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun CertificatePreviewCanvas(
    data: CertificateData,
    fonts: CertificateTypefaces,
    modifier: Modifier = Modifier,
    enableZoom: Boolean = false,
    onScaleChanged: ((Float) -> Unit)? = null,
) {
    val context = LocalContext.current
    val previewDesc = stringResource(R.string.cd_certificate_preview)

    val customLogo: Bitmap? by produceState<Bitmap?>(initialValue = null, key1 = data.customLogoUri) {
        value = data.customLogoUri?.let { uri ->
            withContext(Dispatchers.IO) {
                CertificateBitmapLoader.decodeScaledBitmap(context, uri, 512)
            }
        }
    }
    val customStamp: Bitmap? by produceState<Bitmap?>(initialValue = null, key1 = data.customStampUri) {
        value = data.customStampUri?.let { uri ->
            withContext(Dispatchers.IO) {
                CertificateBitmapLoader.decodeScaledBitmap(context, uri, 512)
            }
        }
    }

    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    val gestureModifier = if (enableZoom) {
        Modifier
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    val newScale = (scale * zoom).coerceIn(1f, 3.5f)
                    scale = newScale
                    if (newScale > 1f) {
                        val maxX = size.width * (newScale - 1f) / 2f
                        val maxY = size.height * (newScale - 1f) / 2f
                        offset = Offset(
                            x = (offset.x + pan.x).coerceIn(-maxX, maxX),
                            y = (offset.y + pan.y).coerceIn(-maxY, maxY),
                        )
                    } else {
                        offset = Offset.Zero
                    }
                    onScaleChanged?.invoke(newScale)
                }
            }
            .pointerInput(Unit) {
                detectTapGestures(
                    onDoubleTap = {
                        if (scale > 1.1f) {
                            scale = 1f
                            offset = Offset.Zero
                        } else {
                            scale = 2f
                        }
                        onScaleChanged?.invoke(scale)
                    },
                )
            }
    } else {
        Modifier
    }

    val ratio = CertificateRenderer.VIRTUAL_WIDTH / CertificateRenderer.VIRTUAL_HEIGHT

    Box(
        modifier = modifier
            .then(gestureModifier)
            .semantics { contentDescription = previewDesc }
            .testTag("certificate_preview_canvas"),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(ratio)
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    translationX = offset.x,
                    translationY = offset.y,
                )
                .shadow(
                    elevation = 12.dp,
                    shape = RoundedCornerShape(6.dp),
                    ambientColor = MaterialTheme.colorScheme.primary,
                    spotColor = MaterialTheme.colorScheme.primary,
                )
                .clip(RoundedCornerShape(6.dp))
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(6.dp),
                ),
            color = MaterialTheme.colorScheme.surface,
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(0.dp),
            ) {
                val scaleX = size.width / CertificateRenderer.VIRTUAL_WIDTH
                val scaleY = size.height / CertificateRenderer.VIRTUAL_HEIGHT
                drawIntoCanvas { canvas ->
                    val native = canvas.nativeCanvas
                    native.save()
                    native.scale(scaleX, scaleY)
                    CertificateRenderer.render(
                        canvas = native,
                        data = data,
                        fonts = fonts,
                        customLogo = customLogo,
                        customStamp = customStamp,
                    )
                    native.restore()
                }
            }
        }
    }
}
