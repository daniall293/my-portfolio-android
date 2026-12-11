package com.personal.myportfolio.core

import java.text.NumberFormat
import java.util.Locale

object PersianFormatter {

    private val persianDigits = charArrayOf(
        '۰', '۱', '۲', '۳', '۴',
        '۵', '۶', '۷', '۸', '۹'
    )

    fun toPersianDigits(value: String): String {
        return buildString(value.length) {
            value.forEach { character ->
                when {
                    character in '0'..'9' -> {
                        append(persianDigits[character.digitToInt()])
                    }

                    character == ',' -> append('٬')
                    character == '-' -> append('−')
                    else -> append(character)
                }
            }
        }
    }

    fun formatNumber(value: Long): String {
        val formatted = NumberFormat.getInstance(Locale.US).format(value)
        return toPersianDigits(formatted)
    }

    fun formatMoney(
        amount: Long,
        currency: String = "تومان"
    ): String {
        return "${formatNumber(amount)} $currency"
    }
}
