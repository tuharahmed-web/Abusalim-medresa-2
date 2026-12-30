package com.example.certificate

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.os.Build

internal object CertColors {
    val EmeraldDeep = Color.parseColor("#073F2A")
    val EmeraldDark = Color.parseColor("#0A5235")
    val EmeraldMid = Color.parseColor("#13724B")
    val EmeraldBorderTile = Color.parseColor("#08442C")
    val TealSeal = Color.parseColor("#0D4E4E")
    val MintSeal = Color.parseColor("#82D4A8")
    val Gold = Color.parseColor("#C99B2E")
    val GoldBright = Color.parseColor("#E7BE57")
    val GoldLight = Color.parseColor("#F6DF92")
    val GoldDeep = Color.parseColor("#8F6814")
    val Cream = Color.parseColor("#FBF7EA")
    val Ink = Color.parseColor("#0E2E20")
    val InkSub = Color.parseColor("#264837")
    val Muted = Color.parseColor("#4D6A5B")
    val DuaTint = Color.parseColor("#1213724B")
    val White = Color.WHITE
}

internal object CertificateFrames {

    const val WIDTH = 1160f
    const val HEIGHT = 820f

    fun drawClassicFrame(canvas: Canvas) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        // Outer emerald geometric tile pattern
        paint.color = CertColors.EmeraldBorderTile
        canvas.drawRect(0f, 0f, WIDTH, HEIGHT, paint)

        val tile = 40f
        val diamondPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.parseColor("#D5A638")
            strokeWidth = 1.4f
        }
        val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.parseColor("#F5DD8B")
            strokeWidth = 1.1f
        }
        val dPath = Path()
        var ty = 0f
        while (ty < HEIGHT) {
            var tx = 0f
            while (tx < WIDTH) {
                dPath.reset()
                dPath.moveTo(tx + 20f, ty + 2f)
                dPath.lineTo(tx + 38f, ty + 20f)
                dPath.lineTo(tx + 20f, ty + 38f)
                dPath.lineTo(tx + 2f, ty + 20f)
                dPath.close()
                canvas.drawPath(dPath, diamondPaint)
                canvas.drawCircle(tx + 20f, ty + 20f, 5f, dotPaint)
                tx += tile
            }
            ty += tile
        }

        // Cream inner parchment
        val innerRect = RectF(24f, 24f, WIDTH - 24f, HEIGHT - 24f)
        paint.style = Paint.Style.FILL
        paint.color = CertColors.Cream
        canvas.drawRoundRect(innerRect, 14f, 14f, paint)

        // Gold gradient stroke border
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 4.6f
        paint.shader = LinearGradient(
            0f, 0f, WIDTH, HEIGHT,
            intArrayOf(CertColors.GoldLight, CertColors.Gold, CertColors.GoldDeep),
            null, Shader.TileMode.CLAMP,
        )
        canvas.drawRoundRect(innerRect, 14f, 14f, paint)
        paint.shader = null

        // Inner dark emerald crisp line
        paint.color = CertColors.EmeraldDark
        paint.strokeWidth = 1.8f
        canvas.drawRoundRect(RectF(34f, 34f, WIDTH - 34f, HEIGHT - 34f), 10f, 10f, paint)

        // Dashed delicate gold line
        paint.color = Color.parseColor("#D9AE46")
        paint.strokeWidth = 1.1f
        paint.pathEffect = DashPathEffect(floatArrayOf(5f, 3.5f), 0f)
        canvas.drawRoundRect(RectF(41f, 41f, WIDTH - 41f, HEIGHT - 41f), 8f, 8f, paint)
        paint.pathEffect = null

        // Subtle mosque silhouette watermark
        drawClassicMosqueWatermark(canvas)

        // Hanging Islamic lanterns left & right
        drawLantern(canvas, 92f, 34f, 112f, 1.0f, CertColors.EmeraldMid, CertColors.GoldDeep, CertColors.GoldLight)
        drawLantern(canvas, 126f, 34f, 80f, 0.72f, CertColors.Gold, CertColors.GoldDeep, CertColors.GoldLight)
        drawLantern(canvas, WIDTH - 92f, 34f, 112f, 1.0f, CertColors.EmeraldMid, CertColors.GoldDeep, CertColors.GoldLight)
        drawLantern(canvas, WIDTH - 126f, 34f, 80f, 0.72f, CertColors.Gold, CertColors.GoldDeep, CertColors.GoldLight)

        // Stacked books & open Quran on wooden rehal bottom-left
        drawRehalAndQuran(canvas, 56f, 682f)

        // Subtle ornamental divider flourish on bottom-right mirroring visual weight
        drawCornerStar(canvas, 46f, 46f)
        drawCornerStar(canvas, WIDTH - 46f, 46f)
        drawCornerStar(canvas, 46f, HEIGHT - 46f)
        drawCornerStar(canvas, WIDTH - 46f, HEIGHT - 46f)
    }

    fun drawRoyalFrame(canvas: Canvas) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        // Deep emerald base
        paint.color = CertColors.EmeraldBorderTile
        canvas.drawRect(0f, 0f, WIDTH, HEIGHT, paint)

        // Subtle geometric lattice background
        val latticePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.argb(38, 246, 223, 146)
            strokeWidth = 1f
        }
        val path = Path()
        var gy = 0f
        while (gy < HEIGHT) {
            var gx = 0f
            while (gx < WIDTH) {
                path.reset()
                path.moveTo(gx + 24f, gy + 4f)
                path.lineTo(gx + 44f, gy + 24f)
                path.lineTo(gx + 24f, gy + 44f)
                path.lineTo(gx + 4f, gy + 24f)
                path.close()
                canvas.drawPath(path, latticePaint)
                gx += 48f
            }
            gy += 48f
        }

        // Cream sheet rising into central arched recess
        val creamPath = Path().apply {
            moveTo(32f, 208f)
            quadTo(280f, 208f, 430f, 242f)
            quadTo(580f, 175f, 730f, 242f)
            quadTo(880f, 208f, 1128f, 208f)
            lineTo(1128f, 772f)
            quadTo(1128f, 790f, 1110f, 790f)
            lineTo(50f, 790f)
            quadTo(32f, 790f, 32f, 772f)
            close()
        }
        paint.style = Paint.Style.FILL
        paint.color = CertColors.Cream
        canvas.drawPath(creamPath, paint)

        paint.style = Paint.Style.STROKE
        paint.color = Color.parseColor("#D8AB3C")
        paint.strokeWidth = 4f
        canvas.drawPath(creamPath, paint)

        // Top royal emerald arch header
        val archPath = Path().apply {
            moveTo(22f, 22f)
            lineTo(1138f, 22f)
            lineTo(1138f, 206f)
            quadTo(880f, 206f, 725f, 240f)
            quadTo(580f, 170f, 435f, 240f)
            quadTo(280f, 206f, 22f, 206f)
            close()
        }
        paint.style = Paint.Style.FILL
        paint.shader = LinearGradient(
            0f, 0f, WIDTH, 260f,
            intArrayOf(CertColors.EmeraldDeep, Color.parseColor("#116745"), CertColors.EmeraldDeep),
            null, Shader.TileMode.CLAMP,
        )
        canvas.drawPath(archPath, paint)
        paint.shader = null

        // Subtle lattice clipped inside arch
        canvas.save()
        canvas.clipPath(archPath)
        latticePaint.color = Color.argb(32, 246, 223, 146)
        gy = 0f
        while (gy < 260f) {
            var gx = 0f
            while (gx < WIDTH) {
                path.reset()
                path.moveTo(gx + 24f, gy + 4f)
                path.lineTo(gx + 44f, gy + 24f)
                path.lineTo(gx + 24f, gy + 44f)
                path.lineTo(gx + 4f, gy + 24f)
                path.close()
                canvas.drawPath(path, latticePaint)
                gx += 48f
            }
            gy += 48f
        }
        canvas.restore()

        paint.style = Paint.Style.STROKE
        paint.color = Color.parseColor("#D8AB3C")
        paint.strokeWidth = 3.5f
        canvas.drawPath(archPath, paint)

        // Hanging gold-trimmed lanterns inside top corners
        drawLantern(canvas, 68f, 24f, 114f, 0.92f, CertColors.EmeraldMid, CertColors.GoldLight, CertColors.GoldLight)
        drawLantern(canvas, WIDTH - 68f, 24f, 114f, 0.92f, CertColors.EmeraldMid, CertColors.GoldLight, CertColors.GoldLight)

        // Subtle bottom-left and bottom-right mosque silhouettes
        val silPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.argb(26, 10, 82, 53)
        }
        drawMiniMosque(canvas, 44f, 786f, 1f, silPaint)
        drawMiniMosque(canvas, 1116f, 786f, -1f, silPaint)

        // Corner 8-pointed gold stars
        drawCornerStar(canvas, 38f, 38f)
        drawCornerStar(canvas, WIDTH - 38f, 38f)
        drawCornerStar(canvas, 38f, HEIGHT - 38f)
        drawCornerStar(canvas, WIDTH - 38f, HEIGHT - 38f)
    }

    private fun drawClassicMosqueWatermark(canvas: Canvas) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.argb(15, 10, 82, 53)
        }
        // Left minaret
        canvas.drawRect(82f, 430f, 120f, 760f, paint)
        val p = Path().apply {
            moveTo(82f, 430f)
            quadTo(101f, 372f, 120f, 430f)
            close()
        }
        canvas.drawPath(p, paint)

        // Right minaret
        canvas.drawRect(1040f, 430f, 1078f, 760f, paint)
        p.reset()
        p.moveTo(1040f, 430f)
        p.quadTo(1059f, 372f, 1078f, 430f)
        p.close()
        canvas.drawPath(p, paint)

        // Center twin domes
        p.reset()
        p.moveTo(310f, 760f)
        p.lineTo(310f, 635f)
        p.quadTo(445f, 500f, 580f, 635f)
        p.quadTo(715f, 500f, 850f, 635f)
        p.lineTo(850f, 760f)
        p.close()
        canvas.drawPath(p, paint)
    }

    private fun drawMiniMosque(canvas: Canvas, baseX: Float, baseY: Float, dir: Float, paint: Paint) {
        canvas.save()
        canvas.translate(baseX, baseY)
        canvas.scale(dir, 1f)
        canvas.drawRect(0f, -145f, 22f, 0f, paint)
        val p = Path().apply {
            moveTo(0f, -145f)
            quadTo(11f, -176f, 22f, -145f)
            close()
        }
        canvas.drawPath(p, paint)
        p.reset()
        p.moveTo(22f, 0f)
        p.lineTo(22f, -72f)
        p.quadTo(72f, -135f, 122f, -72f)
        p.lineTo(122f, 0f)
        p.close()
        canvas.drawPath(p, paint)
        canvas.restore()
    }

    private fun drawLantern(
        canvas: Canvas,
        x: Float,
        topY: Float,
        cordEndY: Float,
        scale: Float,
        bodyColor: Int,
        strokeColor: Int,
        glowColor: Int,
    ) {
        val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = strokeColor
            strokeWidth = 1.8f
            style = Paint.Style.STROKE
        }
        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = bodyColor
        }
        canvas.drawLine(x, topY, x, cordEndY, stroke)

        val w = 16f * scale
        val h = 48f * scale
        val dome = Path().apply {
            moveTo(x - w, cordEndY + 12f * scale)
            quadTo(x, cordEndY - 6f * scale, x + w, cordEndY + 12f * scale)
            lineTo(x + w * 0.78f, cordEndY + h)
            lineTo(x - w * 0.78f, cordEndY + h)
            close()
        }
        canvas.drawPath(dome, fill)
        canvas.drawPath(dome, stroke)

        // Small finial bottom
        val tip = Path().apply {
            moveTo(x - w * 0.55f, cordEndY + h)
            lineTo(x, cordEndY + h + 10f * scale)
            lineTo(x + w * 0.55f, cordEndY + h)
            close()
        }
        canvas.drawPath(tip, fill)
        canvas.drawPath(tip, stroke)

        // Soft glowing core
        val glow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(90, 246, 223, 146)
            style = Paint.Style.FILL
        }
        canvas.drawCircle(x, cordEndY + 29f * scale, 11f * scale, glow)
        glow.color = glowColor
        canvas.drawCircle(x, cordEndY + 29f * scale, 5.5f * scale, glow)
    }

    private fun drawRehalAndQuran(canvas: Canvas, x: Float, y: Float) {
        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
        val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = CertColors.Gold
            strokeWidth = 1.3f
        }
        canvas.save()
        canvas.translate(x, y)

        // Bottom closed book
        fill.color = CertColors.EmeraldDark
        canvas.drawRoundRect(RectF(0f, 54f, 94f, 67f), 2f, 2f, fill)
        canvas.drawRoundRect(RectF(0f, 54f, 94f, 67f), 2f, 2f, stroke)

        // Second book
        fill.color = CertColors.EmeraldMid
        canvas.drawRoundRect(RectF(6f, 41f, 88f, 54f), 2f, 2f, fill)
        canvas.drawRoundRect(RectF(6f, 41f, 88f, 54f), 2f, 2f, stroke)

        // Wooden Rehal stand
        stroke.color = CertColors.GoldDeep
        stroke.strokeWidth = 4f
        stroke.strokeCap = Paint.Cap.ROUND
        canvas.drawLine(24f, 43f, 52f, 18f, stroke)
        canvas.drawLine(52f, 18f, 80f, 43f, stroke)

        // Open Quran pages
        val page = Path().apply {
            moveTo(16f, 16f)
            quadTo(34f, 10f, 52f, 22f)
            quadTo(70f, 10f, 88f, 16f)
            lineTo(83f, 35f)
            quadTo(67f, 29f, 52f, 37f)
            quadTo(37f, 29f, 21f, 35f)
            close()
        }
        fill.color = Color.parseColor("#FFFDF6")
        canvas.drawPath(page, fill)
        stroke.color = CertColors.Gold
        stroke.strokeWidth = 1.5f
        canvas.drawPath(page, stroke)
        canvas.drawLine(52f, 22f, 52f, 37f, stroke)

        canvas.restore()
    }

    private fun drawCornerStar(canvas: Canvas, cx: Float, cy: Float) {
        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = CertColors.EmeraldDark
            style = Paint.Style.FILL
        }
        val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#F3D77F")
            strokeWidth = 2f
            style = Paint.Style.STROKE
        }
        val rect = RectF(-17f, -17f, 17f, 17f)
        canvas.save()
        canvas.translate(cx, cy)
        canvas.drawRect(rect, fill)
        canvas.drawRect(rect, stroke)
        canvas.rotate(45f)
        canvas.drawRect(rect, fill)
        canvas.drawRect(rect, stroke)
        fill.color = CertColors.Gold
        canvas.drawCircle(0f, 0f, 8.5f, fill)
        stroke.color = CertColors.Cream
        stroke.strokeWidth = 1.5f
        canvas.drawCircle(0f, 0f, 8.5f, stroke)
        canvas.restore()
    }

    fun drawOfficialLogo(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float,
        customLogo: Bitmap?,
        fonts: CertificateTypefaces,
    ) {
        // Outer gold bezel with subtle shadow ring
        val shadow = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(55, 7, 63, 42)
            style = Paint.Style.FILL
        }
        canvas.drawCircle(cx, cy + 3f, radius + 3.5f, shadow)

        val bg = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            style = Paint.Style.FILL
        }
        canvas.drawCircle(cx, cy, radius, bg)

        if (customLogo != null) {
            drawCircularBitmap(canvas, customLogo, cx, cy, radius - 2f)
        } else {
            drawVectorAbusalimSeal(
                canvas = canvas,
                cx = cx,
                cy = cy,
                radius = radius - 2f,
                isStamp = false,
                fonts = fonts,
            )
        }

        val bezel = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = CertColors.Gold
            style = Paint.Style.STROKE
            strokeWidth = 3.2f
        }
        canvas.drawCircle(cx, cy, radius, bezel)
    }

    fun drawOfficialStamp(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float,
        customStamp: Bitmap?,
        fonts: CertificateTypefaces,
    ) {
        canvas.save()
        canvas.translate(cx, cy)
        canvas.rotate(-10f)

        if (customStamp != null) {
            val dest = RectF(-radius, -radius, radius, radius)
            val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).apply {
                alpha = 230
                // Multiply blends white stamp backgrounds cleanly onto cream parchment
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    blendMode = android.graphics.BlendMode.MULTIPLY
                } else {
                    xfermode = PorterDuffXfermode(PorterDuff.Mode.MULTIPLY)
                }
            }
            val clipPath = Path().apply { addCircle(0f, 0f, radius, Path.Direction.CW) }
            canvas.save()
            canvas.clipPath(clipPath)
            canvas.drawBitmap(customStamp, null, dest, paint)
            canvas.restore()
        } else {
            val stampLayer = canvas.saveLayerAlpha(-radius - 8f, -radius - 8f, radius + 8f, radius + 8f, 224)
            drawVectorAbusalimSeal(
                canvas = canvas,
                cx = 0f,
                cy = 0f,
                radius = radius,
                isStamp = true,
                fonts = fonts,
            )
            canvas.restoreToCount(stampLayer)
        }

        canvas.restore()
    }

    private fun drawCircularBitmap(canvas: Canvas, bitmap: Bitmap, cx: Float, cy: Float, radius: Float) {
        val shader = BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
        val matrix = Matrix()
        val diameter = radius * 2f
        val scale = maxOf(diameter / bitmap.width.toFloat(), diameter / bitmap.height.toFloat())
        val dx = cx - (bitmap.width * scale) / 2f
        val dy = cy - (bitmap.height * scale) / 2f
        matrix.setScale(scale, scale)
        matrix.postTranslate(dx, dy)
        shader.setLocalMatrix(matrix)

        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).apply {
            this.shader = shader
        }
        canvas.drawCircle(cx, cy, radius, paint)
    }

    /**
     * Draws a razor-sharp circular Abusalim Online Madrasa emblem matching the user's
     * deep teal (#0D4E4E) & mint green (#82D4A8) seal identity, with real curved text.
     */
    private fun drawVectorAbusalimSeal(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float,
        isStamp: Boolean,
        fonts: CertificateTypefaces,
    ) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        val s = radius / 100f

        canvas.save()
        canvas.translate(cx, cy)

        if (isStamp) {
            paint.style = Paint.Style.STROKE
            paint.color = CertColors.TealSeal
            paint.strokeWidth = 4.5f * s
            canvas.drawCircle(0f, 0f, 94f * s, paint)

            paint.color = CertColors.MintSeal
            paint.strokeWidth = 2.1f * s
            paint.pathEffect = DashPathEffect(floatArrayOf(6f * s, 4f * s), 0f)
            canvas.drawCircle(0f, 0f, 86f * s, paint)
            paint.pathEffect = null

            paint.color = CertColors.TealSeal
            paint.strokeWidth = 2.8f * s
            canvas.drawCircle(0f, 0f, 59f * s, paint)
        } else {
            // Solid mint outer ring + deep teal band + crisp white core
            paint.style = Paint.Style.FILL
            paint.color = CertColors.MintSeal
            canvas.drawCircle(0f, 0f, 99f * s, paint)

            paint.color = CertColors.TealSeal
            canvas.drawCircle(0f, 0f, 93f * s, paint)

            paint.color = Color.WHITE
            canvas.drawCircle(0f, 0f, 60f * s, paint)

            paint.style = Paint.Style.STROKE
            paint.color = CertColors.MintSeal
            paint.strokeWidth = 2.8f * s
            canvas.drawCircle(0f, 0f, 60f * s, paint)
        }

        // Top curved Amharic text
        val topTextR = 73.5f * s
        val topArc = Path().apply {
            addArc(
                RectF(-topTextR, -topTextR, topTextR, topTextR),
                188f,
                164f,
            )
        }
        val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.CENTER
            color = if (isStamp) CertColors.TealSeal else Color.WHITE
            typeface = fonts.ethiopicBold
            textSize = 13.5f * s
        }
        canvas.drawTextOnPath("አቡሳሊም ኦንላይን መድረሳ", topArc, 0f, 4f * s, textPaint)

        // Bottom curved English text
        val botTextR = 76.5f * s
        val botArc = Path().apply {
            addArc(
                RectF(-botTextR, -botTextR, botTextR, botTextR),
                172f,
                -164f,
            )
        }
        textPaint.typeface = fonts.latinBold
        textPaint.textSize = 10.2f * s
        canvas.drawTextOnPath("AbuSalim Online Madrasa", botArc, 0f, 2f * s, textPaint)

        // Side decorative diamond dots
        val dotFill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = if (isStamp) CertColors.TealSeal else CertColors.MintSeal
            style = Paint.Style.FILL
        }
        canvas.drawCircle(-76f * s, 0f, 3.2f * s, dotFill)
        canvas.drawCircle(76f * s, 0f, 3.2f * s, dotFill)

        // Center Mosque Dome + Open Book icon
        val iconStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = CertColors.TealSeal
            strokeWidth = 3f * s
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val iconFill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = CertColors.TealSeal
        }

        val dome = Path().apply {
            moveTo(-30f * s, 6f * s)
            quadTo(-30f * s, -20f * s, 0f, -34f * s)
            quadTo(30f * s, -20f * s, 30f * s, 6f * s)
        }
        canvas.drawPath(dome, iconStroke)

        // Small crescent finial
        iconFill.color = CertColors.MintSeal
        canvas.drawCircle(0f, -39f * s, 5.5f * s, iconFill)
        iconFill.color = CertColors.TealSeal

        // Open Quran book
        val book = Path().apply {
            moveTo(-34f * s, 10f * s)
            quadTo(-17f * s, 2f * s, 0f, 12f * s)
            quadTo(17f * s, 2f * s, 34f * s, 10f * s)
            lineTo(30f * s, 22f * s)
            quadTo(15f * s, 15f * s, 0f, 24f * s)
            quadTo(-15f * s, 15f * s, -30f * s, 22f * s)
            close()
        }
        canvas.drawPath(book, iconFill)

        // Center Arabic title inside seal
        val centerAr = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.CENTER
            color = CertColors.TealSeal
            typeface = fonts.arabicBold
            textSize = 11.5f * s
        }
        canvas.drawText("مدرسة أبي سالم", 0f, 40f * s, centerAr)

        canvas.restore()
    }
}
