package com.example.certificate

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import com.example.data.CertificateData
import com.example.data.CertificateTemplate

object CertificateRenderer {

    const val VIRTUAL_WIDTH = 1160f
    const val VIRTUAL_HEIGHT = 820f

    fun render(
        canvas: Canvas,
        data: CertificateData,
        fonts: CertificateTypefaces,
        customLogo: Bitmap?,
        customStamp: Bitmap?,
    ) {
        when (data.template) {
            CertificateTemplate.CLASSIC -> renderClassic(canvas, data, fonts, customLogo, customStamp)
            CertificateTemplate.ROYAL -> renderRoyal(canvas, data, fonts, customLogo, customStamp)
        }
    }

    private fun renderClassic(
        canvas: Canvas,
        data: CertificateData,
        fonts: CertificateTypefaces,
        customLogo: Bitmap?,
        customStamp: Bitmap?,
    ) {
        CertificateFrames.drawClassicFrame(canvas)

        val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        // -------- Header (y: 52..188) --------
        // Left Brand (Arabic + English)
        drawCenteredText(canvas, "مدرسة أبي سالم", 300f, 96f, 34f, CertColors.EmeraldDark, fonts.amiriBold, 340f)
        drawCenteredText(canvas, "Abusalim Online Madrasa", 300f, 126f, 17f, CertColors.EmeraldMid, fonts.latinBold, 340f)
        drawCenteredText(canvas, "تعليم أصيل قائم على القرآن والسنة وفهم السلف", 300f, 152f, 13.5f, CertColors.InkSub, fonts.arabicRegular, 360f)

        // Center Official Logo
        CertificateFrames.drawOfficialLogo(canvas, 580f, 118f, 64f, customLogo, fonts)

        // Right Brand (Amharic)
        drawCenteredText(canvas, "አቡሳሊም ኦንላይን መድረሳ", 860f, 102f, 22f, CertColors.EmeraldDark, fonts.ethiopicBold, 360f)
        drawCenteredText(canvas, "በቁርኣን፣ በሐዲስና በሰለፎች ግንዛቤ", 860f, 130f, 13.5f, CertColors.InkSub, fonts.ethiopicRegular, 350f)
        drawCenteredText(canvas, "የተመሠረተ እውነተኛ ትምህርት", 860f, 151f, 13.5f, CertColors.InkSub, fonts.ethiopicRegular, 350f)

        // -------- Ribbon Title Banner (y: 202..294) --------
        val ribbonRect = RectF(270f, 200f, 890f, 286f)
        paint.style = Paint.Style.FILL
        paint.shader = LinearGradient(
            0f, ribbonRect.top, 0f, ribbonRect.bottom,
            intArrayOf(Color.parseColor("#0D5E3E"), CertColors.EmeraldDeep),
            null, Shader.TileMode.CLAMP,
        )
        canvas.drawRoundRect(ribbonRect, 43f, 43f, paint)
        paint.shader = null

        paint.style = Paint.Style.STROKE
        paint.color = CertColors.Gold
        paint.strokeWidth = 3f
        canvas.drawRoundRect(ribbonRect, 43f, 43f, paint)

        paint.color = Color.argb(90, 246, 223, 146)
        paint.strokeWidth = 1.5f
        canvas.drawRoundRect(RectF(276f, 206f, 884f, 280f), 38f, 38f, paint)

        drawCenteredText(canvas, "شَهَادَةُ إِتْمَامِ دَوْرَةٍ", 580f, 245f, 36f, CertColors.GoldLight, fonts.amiriBold, 540f)
        drawCenteredText(canvas, "የኮርስ ማጠናቀቂያ የምስክር ወረቀት", 580f, 272f, 16.5f, Color.WHITE, fonts.ethiopicBold, 540f)

        // English subtitle below ribbon
        drawCenteredText(
            canvas = canvas,
            text = "CERTIFICATE OF COURSE COMPLETION",
            cx = 580f,
            y = 307f,
            size = 12f,
            color = Color.parseColor("#825E12"),
            typeface = fonts.latinBold,
            maxWidth = 600f,
            letterSpacing = 0.2f,
        )

        // -------- Intro Statement (y: 325..382) --------
        drawCenteredText(canvas, "تشهد إدارة مدرسة أبي سالم أونلاين بأن الطالب / الطالبة:", 580f, 338f, 20f, CertColors.EmeraldDark, fonts.amiriBold, 900f)
        drawCenteredText(canvas, "የአቡሳሊም ኦንላይን መድረሳ አስተዳደር እንዲህ ይመሰክራል፡-", 580f, 362f, 14.5f, CertColors.InkSub, fonts.ethiopicBold, 900f)
        drawCenteredText(canvas, "The administration of Abusalim Online Madrasa certifies that:", 580f, 382f, 12.5f, CertColors.Muted, fonts.latinRegular, 900f)

        // -------- Student Field (y: 400..470) --------
        drawFieldRow(
            canvas = canvas,
            leftLabel = "የተማሪው/ዋ ስም (Student)",
            rightLabel = "اسم الطالب / الطالبة:",
            line1 = data.studentAm,
            line2 = data.studentAr,
            line3 = data.studentEn,
            baselineY = 466f,
            xStart = 96f,
            xEnd = 1064f,
            labelWidth = 220f,
            fonts = fonts,
        )

        // -------- Course Field (y: 486..556) --------
        drawFieldRow(
            canvas = canvas,
            leftLabel = "ያጠናቀቀው/ት ኮርስ (Course)",
            rightLabel = "قد أتمّ بنجاح دورة:",
            line1 = data.courseAm,
            line2 = data.courseAr,
            line3 = data.courseEn,
            baselineY = 550f,
            xStart = 96f,
            xEnd = 1064f,
            labelWidth = 220f,
            fonts = fonts,
        )

        // -------- Dua Box (y: 568..636) --------
        val duaRect = RectF(96f, 568f, 1064f, 636f)
        paint.style = Paint.Style.FILL
        paint.color = CertColors.DuaTint
        canvas.drawRect(duaRect, paint)

        paint.style = Paint.Style.STROKE
        paint.color = Color.argb(150, 201, 155, 46)
        paint.strokeWidth = 1.6f
        canvas.drawLine(duaRect.left, duaRect.top, duaRect.right, duaRect.top, paint)
        canvas.drawLine(duaRect.left, duaRect.bottom, duaRect.right, duaRect.bottom, paint)

        drawCenteredText(canvas, data.gender.arabicDua, 580f, 593f, 17.5f, CertColors.EmeraldDark, fonts.amiriBold, 930f)
        drawCenteredText(canvas, "አላህ በዕውቀትና በሥራ ይጨምርልዎት፤ በዱንያም በአኺራም ስኬትን ይስጠዎት።", 580f, 613f, 12.8f, CertColors.InkSub, fonts.ethiopicBold, 930f)
        drawCenteredText(canvas, "May Allah increase you in beneficial knowledge and righteous deeds, and grant you success in this life and the next.", 580f, 630f, 11f, CertColors.Muted, fonts.latinRegular, 930f)

        // -------- Footer Signatures + Seal (y: 650..742) --------
        // Ayah right above instructor/student signatures
        drawRightText(canvas, "قَالَ تَعَالَى: ﴿ وَمَا تَوْفِيقِي إِلَّا بِاللَّهِ ﴾ (هود: ٨٨)", 1054f, 666f, 15f, CertColors.EmeraldDark, fonts.amiriBold, 420f)
        drawRightText(canvas, "«መገጠሜም በአላህ እንጂ በሌላ አይደለም» (ሁድ: 88)", 1054f, 683f, 11f, CertColors.Muted, fonts.ethiopicRegular, 420f)

        drawSignatureSlot(canvas, 170f, 345f, 710f, data.formattedDateEc, "ቀን (ዓ.ል.) | التاريخ", "Date", fonts)
        drawSignatureSlot(canvas, 365f, 520f, 710f, data.displayCertNo, "የአስተዳደር ፊርማ", "توقيع المدير | Director", fonts)

        if (data.showStamp) {
            CertificateFrames.drawOfficialStamp(canvas, 598f, 696f, 54f, customStamp, fonts)
        }

        drawSignatureSlot(canvas, 680f, 855f, 710f, "", "የመምህሩ/ቷ ፊርማ", "توقيع الأستاذ/ة | Instructor", fonts)
        drawSignatureSlot(canvas, 875f, 1054f, 710f, "", "የተማሪው/ዋ ፊርማ", "توقيع الطالب/ة | Student", fonts)

        // -------- Bottom Motto Pill (y: 748..784) --------
        drawMottoPill(
            canvas = canvas,
            cx = 580f,
            topY = 746f,
            arText = "بالعلم نرتقي .. وبالعمل نبلغ الآمال",
            amText = "በዕውቀት እንራመዳለን .. በሥራ ስኬትን እንጨብጣለን",
            fonts = fonts,
        )
    }

    private fun renderRoyal(
        canvas: Canvas,
        data: CertificateData,
        fonts: CertificateTypefaces,
        customLogo: Bitmap?,
        customStamp: Bitmap?,
    ) {
        CertificateFrames.drawRoyalFrame(canvas)

        val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        // -------- Top Emerald Arch Header (y: 36..210) --------
        // Left Brand
        drawCenteredText(canvas, "Abusalim Online Madrasa", 290f, 76f, 19.5f, CertColors.GoldLight, fonts.latinBold, 360f)
        drawCenteredText(canvas, "مدرسة أبي سالم أونلاين", 290f, 106f, 24f, Color.WHITE, fonts.amiriBold, 360f)
        drawCenteredText(canvas, "አቡሳሊም ኦንላይን መድረሳ", 290f, 134f, 17f, CertColors.GoldBright, fonts.ethiopicBold, 360f)
        drawCenteredText(canvas, "تعليم أصيل قائم على القرآن والسنة وفهم السلف", 290f, 158f, 13f, Color.argb(235, 251, 247, 234), fonts.arabicRegular, 370f)
        drawCenteredText(canvas, "Authentic lessons grounded in Qur'an, Sahih Hadith & the Salaf.", 290f, 177f, 10.5f, Color.argb(220, 251, 247, 234), fonts.latinRegular, 380f)

        // Center Official Logo overlapping arch crest
        CertificateFrames.drawOfficialLogo(canvas, 580f, 128f, 70f, customLogo, fonts)

        // Right Quranic Verse & Title
        drawCenteredText(canvas, "شَهَادَةُ إِتْمَامِ دَوْرَةٍ", 870f, 84f, 34f, CertColors.GoldLight, fonts.amiriBold, 360f)
        drawCenteredText(canvas, "የትምህርት ማጠናቀቂያ ምስክር ወረቀት", 870f, 114f, 15.5f, Color.WHITE, fonts.ethiopicBold, 360f)
        drawCenteredText(canvas, "﴿ وَقُل رَّبِّ زِدْنِي عِلْمًا ﴾ (طه: ١١٤)", 870f, 148f, 18.5f, CertColors.GoldBright, fonts.amiriBold, 360f)
        drawCenteredText(canvas, "«ጌታዬ ሆይ! ዕውቀትን ጨምርልኝም በል» (ጣሃ: 114)", 870f, 172f, 11.5f, Color.argb(235, 251, 247, 234), fonts.ethiopicRegular, 370f)

        // -------- Body Title (y: 256..330) --------
        drawCenteredText(canvas, "شَهَادَةُ إِتْمَامِ دَوْرَةٍ", 580f, 286f, 37f, CertColors.EmeraldDark, fonts.amiriBold, 600f)
        drawCenteredText(canvas, "የኮርስ ማጠናቀቂያ የምስክር ወረቀት", 580f, 315f, 18f, CertColors.EmeraldMid, fonts.ethiopicBold, 600f)
        drawCenteredText(canvas, "CERTIFICATE OF COURSE COMPLETION", 580f, 336f, 11.5f, Color.parseColor("#845E12"), fonts.latinBold, 600f, 0.2f)

        // -------- Bilingual Statement (y: 356..382) --------
        drawLeftText(canvas, "የአቡሳሊም ኦንላይን መድረሳ አስተዳደር እንዲህ ይመሰክራል፡-", 94f, 372f, 14f, CertColors.EmeraldDark, fonts.ethiopicBold, 480f)
        drawRightText(canvas, "تشهد إدارة مدرسة أبي سالم أونلاين بأن:", 1066f, 372f, 19.5f, CertColors.EmeraldDark, fonts.amiriBold, 480f)

        // -------- Student & Course Fields --------
        drawFieldRow(
            canvas = canvas,
            leftLabel = "የተማሪው/ዋ ስም (Student)",
            rightLabel = "اسم الطالب / الطالبة:",
            line1 = data.studentAm,
            line2 = data.studentAr,
            line3 = data.studentEn,
            baselineY = 454f,
            xStart = 94f,
            xEnd = 1066f,
            labelWidth = 210f,
            fonts = fonts,
        )

        drawFieldRow(
            canvas = canvas,
            leftLabel = "ያጠናቀቀው/ት ኮርስ (Course)",
            rightLabel = "قد أتمّ بنجاح دورة:",
            line1 = data.courseAm,
            line2 = data.courseAr,
            line3 = data.courseEn,
            baselineY = 538f,
            xStart = 94f,
            xEnd = 1066f,
            labelWidth = 210f,
            fonts = fonts,
        )

        // -------- Dual-Column Dua Card (y: 556..608) --------
        val duaRect = RectF(94f, 558f, 1066f, 608f)
        paint.style = Paint.Style.FILL
        paint.color = CertColors.DuaTint
        canvas.drawRoundRect(duaRect, 10f, 10f, paint)
        paint.style = Paint.Style.STROKE
        paint.color = Color.argb(120, 201, 155, 46)
        paint.strokeWidth = 1.2f
        canvas.drawRoundRect(duaRect, 10f, 10f, paint)

        drawLeftText(canvas, "አላህ በዕውቀትና በሥራ ይጨምርልዎት፤ በዱንያም በአኺራም ስኬትን ይስጠዎት።", 112f, 588f, 12.2f, CertColors.InkSub, fonts.ethiopicBold, 455f)
        drawRightText(canvas, data.gender.arabicDua, 1048f, 589f, 16.5f, CertColors.EmeraldDark, fonts.amiriBold, 465f)

        // -------- 4-Column Royal Icon Footer (y: 626..726) --------
        val colW = (1066f - 94f) / 4f
        val centers = FloatArray(4) { i -> 94f + colW * i + colW / 2f }
        val dividers = paint.apply {
            color = Color.argb(120, 201, 155, 46)
            strokeWidth = 1.2f
            style = Paint.Style.STROKE
        }
        for (i in 1..3) {
            val dx = 94f + colW * i
            canvas.drawLine(dx, 628f, dx, 722f, dividers)
        }

        // Draw stamp centered behind Date column
        if (data.showStamp) {
            CertificateFrames.drawOfficialStamp(canvas, centers[1], 666f, 50f, customStamp, fonts)
        }

        drawRoyalFooterBox(canvas, centers[0], colW - 24f, "✎", "", "توقيع المدير", "የአስተዳደር ፊርማ | Director", fonts)
        drawRoyalFooterBox(canvas, centers[1], colW - 24f, "✦", data.formattedDateEc, "التاريخ والختم", "ቀን (ዓ.ል.) እና ማኅተም", fonts)
        drawRoyalFooterBox(canvas, centers[2], colW - 24f, "◈", data.displayCertNo, "توقيع الأستاذ/ة", "የመምህሩ/ቷ ፊርማ | Instructor", fonts)
        drawRoyalFooterBox(canvas, centers[3], colW - 24f, "◉", "", "توقيع الطالب/ة", "የተማሪው/ዋ ፊርማ | Student", fonts)

        // -------- Bottom Motto Pill --------
        drawMottoPill(
            canvas = canvas,
            cx = 580f,
            topY = 742f,
            arText = "والله من وراء القصد",
            amText = "አላህ ዓላማችንን ያውቃል • May Allah accept our efforts",
            fonts = fonts,
        )
    }

    private fun drawFieldRow(
        canvas: Canvas,
        leftLabel: String,
        rightLabel: String,
        line1: String,
        line2: String,
        line3: String,
        baselineY: Float,
        xStart: Float,
        xEnd: Float,
        labelWidth: Float,
        fonts: CertificateTypefaces,
    ) {
        val lineStart = xStart + labelWidth + 14f
        val lineEnd = xEnd - labelWidth - 14f
        val centerX = (lineStart + lineEnd) / 2f
        val maxValWidth = lineEnd - lineStart - 16f

        // Left & right labels
        drawLeftText(canvas, leftLabel, xStart, baselineY - 4f, 13.5f, CertColors.EmeraldDark, fonts.ethiopicBold, labelWidth)
        drawRightText(canvas, rightLabel, xEnd, baselineY - 3f, 18.5f, CertColors.EmeraldDark, fonts.amiriBold, labelWidth)

        // Dashed gold underline
        val dash = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = CertColors.Gold
            strokeWidth = 2f
            style = Paint.Style.STROKE
            pathEffect = DashPathEffect(floatArrayOf(6f, 4f), 0f)
        }
        canvas.drawLine(lineStart, baselineY, lineEnd, baselineY, dash)

        // Build non-blank lines stacked neatly above baseline
        data class Entry(val text: String, val size: Float, val color: Int, val tf: Typeface, val gap: Float)
        val entries = mutableListOf<Entry>()
        if (line1.isNotBlank()) entries.add(Entry(line1.trim(), 19.5f, CertColors.Ink, fonts.ethiopicBold, 24f))
        if (line2.isNotBlank()) entries.add(Entry(line2.trim(), 20f, Color.parseColor("#1F4C38"), fonts.amiriBold, 22f))
        if (line3.isNotBlank()) entries.add(Entry(line3.trim(), 13.5f, Color.parseColor("#466656"), fonts.latinBold, 17f))

        var curY = baselineY - 8f
        for (i in entries.indices.reversed()) {
            val e = entries[i]
            drawCenteredText(canvas, e.text, centerX, curY, e.size, e.color, e.tf, maxValWidth)
            curY -= e.gap
        }
    }

    private fun drawSignatureSlot(
        canvas: Canvas,
        xStart: Float,
        xEnd: Float,
        lineY: Float,
        value: String,
        label1: String,
        label2: String,
        fonts: CertificateTypefaces,
    ) {
        val cx = (xStart + xEnd) / 2f
        val width = xEnd - xStart

        if (value.isNotBlank()) {
            drawCenteredText(canvas, value, cx, lineY - 7f, 12.5f, CertColors.EmeraldDark, fonts.ethiopicBold, width)
        }

        val rule = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = CertColors.EmeraldDark
            strokeWidth = 1.5f
            style = Paint.Style.STROKE
            pathEffect = DashPathEffect(floatArrayOf(4f, 3f), 0f)
        }
        canvas.drawLine(xStart, lineY, xEnd, lineY, rule)

        drawCenteredText(canvas, label1, cx, lineY + 15f, 11.2f, CertColors.Ink, fonts.ethiopicBold, width)
        drawCenteredText(canvas, label2, cx, lineY + 29f, 10.5f, CertColors.Muted, fonts.arabicRegular, width)
    }

    private fun drawRoyalFooterBox(
        canvas: Canvas,
        cx: Float,
        maxWidth: Float,
        badgeGlyph: String,
        value: String,
        titleAr: String,
        subtitle: String,
        fonts: CertificateTypefaces,
    ) {
        // Small circular badge icon
        val badgeY = 640f
        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            style = Paint.Style.FILL
        }
        val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = CertColors.Gold
            strokeWidth = 1.6f
            style = Paint.Style.STROKE
        }
        canvas.drawCircle(cx, badgeY, 13f, fill)
        canvas.drawCircle(cx, badgeY, 13f, stroke)
        drawCenteredText(canvas, badgeGlyph, cx, badgeY + 5f, 13f, CertColors.EmeraldDark, fonts.latinBold, 24f)

        val lineY = 682f
        if (value.isNotBlank()) {
            drawCenteredText(canvas, value, cx, lineY - 6f, 12.2f, CertColors.EmeraldDark, fonts.ethiopicBold, maxWidth)
        }

        val rule = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = CertColors.EmeraldDark
            strokeWidth = 1.4f
            style = Paint.Style.STROKE
            pathEffect = DashPathEffect(floatArrayOf(4f, 3f), 0f)
        }
        canvas.drawLine(cx - maxWidth / 2f + 12f, lineY, cx + maxWidth / 2f - 12f, lineY, rule)

        drawCenteredText(canvas, titleAr, cx, lineY + 18f, 14.5f, CertColors.EmeraldDark, fonts.amiriBold, maxWidth)
        drawCenteredText(canvas, subtitle, cx, lineY + 34f, 10.6f, CertColors.InkSub, fonts.ethiopicRegular, maxWidth)
    }

    private fun drawMottoPill(
        canvas: Canvas,
        cx: Float,
        topY: Float,
        arText: String,
        amText: String,
        fonts: CertificateTypefaces,
    ) {
        val pillH = 34f
        val halfW = 335f
        val rect = RectF(cx - halfW, topY, cx + halfW, topY + pillH)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            shader = LinearGradient(
                rect.left, 0f, rect.right, 0f,
                intArrayOf(CertColors.EmeraldDeep, Color.parseColor("#126946"), CertColors.EmeraldDeep),
                null, Shader.TileMode.CLAMP,
            )
        }
        canvas.drawRoundRect(rect, 17f, 17f, paint)
        paint.shader = null
        paint.style = Paint.Style.STROKE
        paint.color = CertColors.Gold
        paint.strokeWidth = 2f
        canvas.drawRoundRect(rect, 17f, 17f, paint)

        val combined = "$arText   |   $amText"
        drawCenteredText(canvas, arText, cx - 140f, topY + 22f, 14.5f, CertColors.GoldLight, fonts.amiriBold, 250f)
        drawCenteredText(canvas, "|", cx, topY + 21f, 13f, CertColors.Gold, fonts.latinBold, 20f)
        drawCenteredText(canvas, amText, cx + 150f, topY + 21f, 11.8f, CertColors.GoldLight, fonts.ethiopicBold, 290f)
        // suppress unused warning
        if (combined.isEmpty()) Unit
    }

    private fun fittedPaint(
        text: String,
        baseSize: Float,
        color: Int,
        typeface: Typeface,
        maxWidth: Float,
        align: Paint.Align,
        letterSpacing: Float = 0f,
    ): Paint {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.SUBPIXEL_TEXT_FLAG).apply {
            this.color = color
            this.typeface = typeface
            this.textSize = baseSize
            this.textAlign = align
            this.letterSpacing = letterSpacing
        }
        val measured = paint.measureText(text)
        if (measured > maxWidth && measured > 0f) {
            paint.textSize = (baseSize * (maxWidth / measured)).coerceAtLeast(7.5f)
        }
        return paint
    }

    private fun drawCenteredText(
        canvas: Canvas,
        text: String,
        cx: Float,
        y: Float,
        size: Float,
        color: Int,
        typeface: Typeface,
        maxWidth: Float,
        letterSpacing: Float = 0f,
    ) {
        if (text.isEmpty()) return
        val p = fittedPaint(text, size, color, typeface, maxWidth, Paint.Align.CENTER, letterSpacing)
        canvas.drawText(text, cx, y, p)
    }

    private fun drawLeftText(
        canvas: Canvas,
        text: String,
        x: Float,
        y: Float,
        size: Float,
        color: Int,
        typeface: Typeface,
        maxWidth: Float,
    ) {
        if (text.isEmpty()) return
        val p = fittedPaint(text, size, color, typeface, maxWidth, Paint.Align.LEFT)
        canvas.drawText(text, x, y, p)
    }

    private fun drawRightText(
        canvas: Canvas,
        text: String,
        x: Float,
        y: Float,
        size: Float,
        color: Int,
        typeface: Typeface,
        maxWidth: Float,
    ) {
        if (text.isEmpty()) return
        val p = fittedPaint(text, size, color, typeface, maxWidth, Paint.Align.RIGHT)
        canvas.drawText(text, x, y, p)
    }
}
