package com.neighbortoolshare.core.catalog.domain

import com.neighbortoolshare.core.auth.domain.VerificationLevel
import com.neighbortoolshare.core.money.Money

object SuggestedDepositCalculator {
    fun suggest(
        replacementValue: Money,
        category: ItemCategory,
        borrowerLevel: VerificationLevel = VerificationLevel.NONE,
    ): Money {
        val baseBps = when (category) {
            ItemCategory.GENERATOR -> 4_000L
            ItemCategory.DRILL, ItemCategory.SAW -> 3_000L
            ItemCategory.LADDER, ItemCategory.VACUUM -> 2_500L
            else -> 2_000L
        }
        val levelFactorBps = when (borrowerLevel) {
            VerificationLevel.TRUSTED_NEIGHBOR -> 7_000L
            VerificationLevel.ID_VERIFIED -> 8_500L
            VerificationLevel.ADDRESS_VERIFIED -> 9_500L
            VerificationLevel.NONE -> 10_000L
        }
        val raw = (replacementValue.amountMinor * baseBps) / 10_000
        val adjusted = (raw * levelFactorBps) / 10_000
        return Money(
            amountMinor = adjusted.coerceAtLeast(500),
            currencyCode = replacementValue.currencyCode,
        )
    }
}
