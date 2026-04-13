package com.neighbortoolshare.core.catalog

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.auth.domain.VerificationLevel
import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.SuggestedDepositCalculator
import com.neighbortoolshare.core.money.Money
import org.junit.Test

class SuggestedDepositCalculatorTest {
    @Test
    fun generator_unverified_usesHigherShare() {
        val deposit = SuggestedDepositCalculator.suggest(
            replacementValue = Money.usd(100_000),
            category = ItemCategory.GENERATOR,
            borrowerLevel = VerificationLevel.NONE,
        )
        assertThat(deposit.amountMinor).isEqualTo(40_000)
    }

    @Test
    fun trustedNeighbor_reducesDeposit() {
        val deposit = SuggestedDepositCalculator.suggest(
            replacementValue = Money.usd(100_000),
            category = ItemCategory.GENERATOR,
            borrowerLevel = VerificationLevel.TRUSTED_NEIGHBOR,
        )
        assertThat(deposit.amountMinor).isEqualTo(28_000)
    }
}
