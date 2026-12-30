package com.example.data

import java.util.Calendar
import java.util.Locale

data class EthiopianDate(
    val day: Int,
    val month: Int,
    val year: Int,
) {
    fun format(): String = String.format(Locale.US, "%02d/%02d/%d ዓ.ል.", day, month, year)
}

object EthiopianCalendar {
    private const val ETHIOPIAN_EPOCH_OFFSET = 1723856

    fun gregorianToJdn(year: Int, month: Int, day: Int): Int {
        val a = (14 - month) / 12
        val y = year + 4800 - a
        val m = month + 12 * a - 3
        return day +
            (153 * m + 2) / 5 +
            365 * y +
            y / 4 -
            y / 100 +
            y / 400 -
            32045
    }

    fun fromGregorian(year: Int, month: Int, day: Int): EthiopianDate {
        val jdn = gregorianToJdn(year, month, day)
        val delta = jdn - ETHIOPIAN_EPOCH_OFFSET
        val r = delta % 1461
        val n = (r % 365) + 365 * (r / 1460)
        val ecYear = 4 * (delta / 1461) + (r / 365) - (r / 1460)
        val ecMonth = (n / 30) + 1
        val ecDay = (n % 30) + 1
        return EthiopianDate(day = ecDay, month = ecMonth, year = ecYear)
    }

    fun todayFormatted(): String {
        val cal = Calendar.getInstance()
        return fromGregorian(
            year = cal.get(Calendar.YEAR),
            month = cal.get(Calendar.MONTH) + 1,
            day = cal.get(Calendar.DAY_OF_MONTH),
        ).format()
    }

    fun normalizeSuffix(raw: String): String {
        val cleaned = raw
            .trim()
            .replace(Regex("\\s*ዓ\\.ል\\.?\\s*$"), "")
            .trim()
        return if (cleaned.isNotEmpty()) "$cleaned ዓ.ል." else "____ / ____ / ______ ዓ.ል."
    }
}
