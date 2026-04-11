package com.neighbortoolshare.core.catalog

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.catalog.domain.PlatformFeeCalculator
import com.neighbortoolshare.core.money.Money
import org.junit.Test

class PlatformFeeCalculatorTest {
    @Test
    fun feeFor_twelvePercentOfRental() {
        val fee = PlatformFeeCalculator.feeFor(Money.usd(10_000))
        assertThat(fee.amountMinor).isEqualTo(1_200)
    }

    @Test
    fun totalWithFee_addsFeeToRental() {
        val total = PlatformFeeCalculator.totalWithFee(Money.usd(2_500))
        assertThat(total.amountMinor).isEqualTo(2_500 + 300)
    }
}
