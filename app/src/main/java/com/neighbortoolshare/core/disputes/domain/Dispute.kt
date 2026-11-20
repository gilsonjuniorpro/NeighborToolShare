package com.neighbortoolshare.core.disputes.domain

import java.time.Instant

data class Dispute(
    val id: String,
    val bookingId: String,
    val openedByUserId: String,
    val reason: String,
    val status: DisputeStatus,
    val openedAt: Instant,
)
