package com.neighbortoolshare.core.money

import com.google.common.truth.Truth.assertThat
import org.junit.Assert.assertThrows
import org.junit.Test
import java.util.Locale

class MoneyTest {
    @Test
    fun plus_sameCurrency_sumsMinorUnits() {
        val total = Money.usd(1_500) + Money.usd(250)
        assertThat(total.amountMinor).isEqualTo(1_750)
        assertThat(total.currencyCode).isEqualTo("USD")
    }

    @Test
    fun minus_sameCurrency_subtractsMinorUnits() {
        val remaining = Money.usd(2_000) - Money.usd(350)
        assertThat(remaining.amountMinor).isEqualTo(1_650)
    }

    @Test
    fun plus_currencyMismatch_throws() {
        assertThrows(IllegalArgumentException::class.java) {
            Money.usd(100) + Money(100, "BRL")
        }
    }

    @Test
    fun sumMoney_aggregatesList() {
        val total = listOf(Money.usd(100), Money.usd(200), Money.usd(50)).sumMoney()
        assertThat(total).isEqualTo(Money.usd(350))
    }

    @Test
    fun formatter_formatsUsdForUsLocale() {
        val formatted = MoneyFormatter.format(Money.usd(1_299), Locale.US)
        assertThat(formatted).isEqualTo("$12.99")
    }

    @Test
    fun invalidCurrencyCode_throws() {
        assertThrows(IllegalArgumentException::class.java) {
            Money(amountMinor = 1, currencyCode = "US")
        }
    }
}
