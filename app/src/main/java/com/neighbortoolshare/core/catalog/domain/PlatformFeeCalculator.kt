package com.neighbortoolshare.core.catalog.domain

import com.neighbortoolshare.core.money.Money

object PlatformFeeCalculator {
    /** 12% platform fee in basis points (1200). */
    const val FEE_BASIS_POINTS: Long = 1_200

    fun feeFor(rental: Money): Money {
        val feeMinor = (rental.amountMinor * FEE_BASIS_POINTS + 5_000) / 10_000
        return Money(amountMinor = feeMinor, currencyCode = rental.currencyCode)
    }

    fun totalWithFee(rental: Money): Money = rental + feeFor(rental)
}
