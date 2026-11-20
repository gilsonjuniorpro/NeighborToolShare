package com.neighbortoolshare.core.disputes.data.mock

import com.neighbortoolshare.core.disputes.domain.DisputeEvidenceItem
import com.neighbortoolshare.core.disputes.domain.DisputeEvidenceRepository
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockDisputeEvidenceApi @Inject constructor() : DisputeEvidenceRepository {
    override suspend fun listForDispute(disputeId: String): List<DisputeEvidenceItem> = listOf(
        DisputeEvidenceItem(
            id = "ev-$disputeId-1",
            disputeId = disputeId,
            label = "Pickup checklist photos",
            kind = "checklist",
            createdAt = Instant.parse("2026-09-01T12:00:00Z"),
        ),
        DisputeEvidenceItem(
            id = "ev-$disputeId-2",
            disputeId = disputeId,
            label = "Return damage note",
            kind = "note",
            createdAt = Instant.parse("2026-09-04T18:00:00Z"),
        ),
    )
}
