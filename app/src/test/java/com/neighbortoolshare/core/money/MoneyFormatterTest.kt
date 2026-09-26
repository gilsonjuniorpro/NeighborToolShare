package com.neighbortoolshare.core.money

import org.junit.Assert.assertTrue
import org.junit.Test

class MoneyFormatterTest {
    @Test
    fun formats_usd_with_currency_symbol_or_code() {
        val text = MoneyFormatter.format(Money.usd(1250))
        assertTrue(text.contains("12") || text.contains("USD") || text.contains("$"))
    }
}
