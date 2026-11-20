package com.neighbortoolshare.core.escrow.domain

import java.time.Duration
import java.time.Instant

object AutoReleasePolicy {
    val LENDER_REVIEW_WINDOW: Duration = Duration.ofHours(48)

    fun shouldAutoRelease(
        hold: DepositHold,
        lenderReviewedAt: Instant?,
        now: Instant = Instant.now(),
    ): Boolean {
        if (hold.status != DepositStatus.HELD && hold.status != DepositStatus.AUTHORIZED) return false
        if (lenderReviewedAt != null) return false
        return !now.isBefore(hold.authorizedAt.plus(LENDER_REVIEW_WINDOW))
    }
}
