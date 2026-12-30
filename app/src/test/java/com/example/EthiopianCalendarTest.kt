package com.example

import com.example.data.EthiopianCalendar
import org.junit.Assert.assertEquals
import org.junit.Test

class EthiopianCalendarTest {

    @Test
    fun dec28_2026_isTahsas19_2019() {
        val ec = EthiopianCalendar.fromGregorian(2026, 12, 28)
        assertEquals(2019, ec.year)
        assertEquals(4, ec.month)
        assertEquals(19, ec.day)
        assertEquals("19/04/2019 ዓ.ል.", ec.format())
    }

    @Test
    fun ethiopianNewYear_sep11_2026_isMeskerem1_2019() {
        val ec = EthiopianCalendar.fromGregorian(2026, 9, 11)
        assertEquals(2019, ec.year)
        assertEquals(1, ec.month)
        assertEquals(1, ec.day)
    }

    @Test
    fun normalizeSuffix_preventsDuplicateEraSuffix() {
        assertEquals("19/04/2019 ዓ.ል.", EthiopianCalendar.normalizeSuffix("19/04/2019 ዓ.ል."))
        assertEquals("19/04/2019 ዓ.ል.", EthiopianCalendar.normalizeSuffix("19/04/2019"))
        assertEquals("____ / ____ / ______ ዓ.ል.", EthiopianCalendar.normalizeSuffix("   "))
    }
}
