package com.neighbortoolshare.core.disputes.domain

import java.time.Instant

data class DisputeEvidenceItem(
    val id: String,
    val disputeId: String,
    val label: String,
    val kind: String,
    val createdAt: Instant,
)

interface DisputeEvidenceRepository {
    suspend fun listForDispute(disputeId: String): List<DisputeEvidenceItem>
}
