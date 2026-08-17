package com.neighbortoolshare.core.escrow

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.escrow.domain.AutoReleasePolicy
import com.neighbortoolshare.core.escrow.domain.DepositHold
import com.neighbortoolshare.core.escrow.domain.DepositStatus
import com.neighbortoolshare.core.money.Money
import org.junit.Test
import java.time.Instant

class AutoReleasePolicyTest {
    @Test
    fun releasesAfterFortyEightHoursWithoutReview() {
        val hold = DepositHold(
            id = "d1",
            bookingId = "b1",
            amount = Money.usd(8000),
            status = DepositStatus.HELD,
            authorizedAt = Instant.parse("2026-08-10T12:00:00Z"),
            idempotencyKey = "k1",
        )
        assertThat(
            AutoReleasePolicy.shouldAutoRelease(
                hold,
                lenderReviewedAt = null,
                now = Instant.parse("2026-08-12T13:00:00Z"),
            ),
        ).isTrue()
    }
}
