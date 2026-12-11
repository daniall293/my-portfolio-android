package com.personal.myportfolio.core

import org.junit.Assert.assertEquals
import org.junit.Test

class PersianFormatterTest {

    @Test
    fun convertsEnglishDigitsToPersian() {
        assertEquals(
            "۰۱۲۳۴۵۶۷۸۹",
            PersianFormatter.toPersianDigits("0123456789")
        )
    }

    @Test
    fun formatsMoneyWithPersianGroupingSeparator() {
        assertEquals(
            "۱۲۳٬۴۵۶ تومان",
            PersianFormatter.formatMoney(123_456)
        )
    }

    @Test
    fun formatsZero() {
        assertEquals(
            "۰ تومان",
            PersianFormatter.formatMoney(0)
        )
    }

    @Test
    fun formatsNegativeAmount() {
        assertEquals(
            "−۲٬۵۰۰ تومان",
            PersianFormatter.formatMoney(-2_500)
        )
    }
}
