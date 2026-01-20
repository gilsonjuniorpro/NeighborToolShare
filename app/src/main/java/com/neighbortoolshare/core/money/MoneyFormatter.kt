package com.neighbortoolshare.core.money

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

object MoneyFormatter {
    fun format(money: Money, locale: Locale = Locale.getDefault()): String {
        val currency = Currency.getInstance(money.currencyCode)
        val fractionDigits = currency.defaultFractionDigits.coerceAtLeast(0)
        val major = BigDecimal.valueOf(money.amountMinor, fractionDigits)
            .setScale(fractionDigits, RoundingMode.UNNECESSARY)
        val formatter = NumberFormat.getCurrencyInstance(locale).apply {
            this.currency = currency
            minimumFractionDigits = fractionDigits
            maximumFractionDigits = fractionDigits
        }
        return formatter.format(major)
    }
}
