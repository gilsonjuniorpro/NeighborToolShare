package com.neighbortoolshare.core.escrow.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.escrow.domain.AuthorizeDepositRequest
import com.neighbortoolshare.core.escrow.domain.DepositHold
import com.neighbortoolshare.core.escrow.domain.DepositRepository
import com.neighbortoolshare.core.escrow.domain.DepositStatus
import com.neighbortoolshare.core.escrow.domain.DepositTransitions
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockDepositApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : DepositRepository {
    @Volatile
    private var holds: List<DepositHold> = emptyList()

    fun clear() {
        holds = emptyList()
    }

    override suspend fun authorize(request: AuthorizeDepositRequest): AppResult<DepositHold> {
        if (!request.amount.isPositive()) {
            return AppResult.failure(AppError.Domain.DepositAuthorizationFailed)
        }
        val existing = holds.firstOrNull { it.idempotencyKey == request.idempotencyKey }
        if (existing != null) return AppResult.success(existing)
        val hold = DepositHold(
            id = idGenerator.next("deposit"),
            bookingId = request.bookingId,
            amount = request.amount,
            status = DepositStatus.AUTHORIZED,
            authorizedAt = Instant.parse("2026-06-16T15:00:00Z"),
            idempotencyKey = request.idempotencyKey,
        )
        return simulator.run {
            holds = holds + hold
            hold
        }
    }

    override suspend fun getHold(bookingId: String): AppResult<DepositHold> {
        val found = holds.firstOrNull { it.bookingId == bookingId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = bookingId))
        return simulator.run { found }
    }

    override suspend fun capture(bookingId: String, amount: Money): AppResult<DepositHold> {
        val existing = holds.firstOrNull { it.bookingId == bookingId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = bookingId))
        if (!DepositTransitions.canTransition(existing.status, DepositStatus.HELD)) {
            return AppResult.failure(AppError.Domain.InvalidBookingTransition)
        }
        if (amount.amountMinor > existing.amount.amountMinor) {
            return AppResult.failure(AppError.Validation(message = "Capture exceeds hold", field = "amount"))
        }
        return simulator.run {
            val updated = existing.copy(status = DepositStatus.HELD)
            holds = holds.map { if (it.bookingId == bookingId) updated else it }
            updated
        }
    }

    override suspend fun release(bookingId: String): AppResult<DepositHold> {
        val existing = holds.firstOrNull { it.bookingId == bookingId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = bookingId))
        val next = when (existing.status) {
            DepositStatus.AUTHORIZED, DepositStatus.HELD, DepositStatus.DISPUTED -> DepositStatus.RELEASED
            else -> return AppResult.failure(AppError.Domain.InvalidBookingTransition)
        }
        if (!DepositTransitions.canTransition(existing.status, next)) {
            return AppResult.failure(AppError.Domain.InvalidBookingTransition)
        }
        return simulator.run {
            val updated = existing.copy(status = next)
            holds = holds.map { if (it.bookingId == bookingId) updated else it }
            updated
        }
    }
}
