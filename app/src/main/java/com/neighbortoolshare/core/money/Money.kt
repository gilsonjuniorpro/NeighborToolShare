package com.neighbortoolshare.core.money

/**
 * Monetary amount in minor units (e.g. cents) with an ISO 4217 currency code.
 * Rental price and deposit holds are separate [Money] values.
 */
data class Money(
    val amountMinor: Long,
    val currencyCode: String = DEFAULT_CURRENCY_CODE,
) {
    init {
        require(currencyCode.length == 3) {
            "currencyCode must be a 3-letter ISO 4217 code"
        }
    }

    operator fun plus(other: Money): Money {
        requireSameCurrency(other)
        return copy(amountMinor = amountMinor + other.amountMinor)
    }

    operator fun minus(other: Money): Money {
        requireSameCurrency(other)
        return copy(amountMinor = amountMinor - other.amountMinor)
    }

    fun isZero(): Boolean = amountMinor == 0L

    fun isPositive(): Boolean = amountMinor > 0L

    private fun requireSameCurrency(other: Money) {
        require(currencyCode == other.currencyCode) {
            "currency mismatch: $currencyCode vs ${other.currencyCode}"
        }
    }

    companion object {
        const val DEFAULT_CURRENCY_CODE = "USD"

        fun zero(currencyCode: String = DEFAULT_CURRENCY_CODE): Money =
            Money(amountMinor = 0L, currencyCode = currencyCode)

        fun usd(amountMinor: Long): Money =
            Money(amountMinor = amountMinor, currencyCode = DEFAULT_CURRENCY_CODE)
    }
}

fun Iterable<Money>.sumMoney(currencyCode: String = Money.DEFAULT_CURRENCY_CODE): Money =
    Money(
        amountMinor = sumOf { it.amountMinor },
        currencyCode = currencyCode,
    )
