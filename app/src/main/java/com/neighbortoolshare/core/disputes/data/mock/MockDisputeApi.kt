package com.neighbortoolshare.core.disputes.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.disputes.domain.Dispute
import com.neighbortoolshare.core.disputes.domain.DisputeRepository
import com.neighbortoolshare.core.disputes.domain.DisputeStatus
import com.neighbortoolshare.core.disputes.domain.OpenDisputeRequest
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockDisputeApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : DisputeRepository {
    @Volatile
    private var disputes: List<Dispute> = emptyList()

    fun clear() {
        disputes = emptyList()
    }

    override suspend fun open(request: OpenDisputeRequest): AppResult<Dispute> {
        if (disputes.any { it.bookingId == request.bookingId && it.status != DisputeStatus.CLOSED }) {
            return AppResult.failure(AppError.Domain.DisputeAlreadyOpen)
        }
        val dispute = Dispute(
            id = idGenerator.next("dispute"),
            bookingId = request.bookingId,
            openedByUserId = request.openedByUserId,
            reason = request.reason,
            status = DisputeStatus.OPEN,
            openedAt = Instant.parse("2026-07-02T15:00:00Z"),
        )
        return simulator.run {
            disputes = disputes + dispute
            dispute
        }
    }

    override suspend fun getByBooking(bookingId: String): AppResult<Dispute> {
        val found = disputes.firstOrNull { it.bookingId == bookingId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = bookingId))
        return simulator.run { found }
    }

    override suspend fun listOpen(): AppResult<List<Dispute>> =
        simulator.run { disputes.filter { it.status != DisputeStatus.CLOSED && it.status != DisputeStatus.DECIDED } }

    override suspend fun transition(disputeId: String, to: DisputeStatus): AppResult<Dispute> {
        val existing = disputes.firstOrNull { it.id == disputeId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = disputeId))
        return simulator.run {
            val updated = existing.copy(status = to)
            disputes = disputes.map { if (it.id == disputeId) updated else it }
            updated
        }
    }
}
