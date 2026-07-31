package com.neighbortoolshare.core.disputes.domain

import com.neighbortoolshare.core.result.AppResult

data class OpenDisputeRequest(
    val bookingId: String,
    val openedByUserId: String,
    val reason: String,
)

interface DisputeRepository {
    suspend fun open(request: OpenDisputeRequest): AppResult<Dispute>
    suspend fun getByBooking(bookingId: String): AppResult<Dispute>
    suspend fun transition(disputeId: String, to: DisputeStatus): AppResult<Dispute>
    suspend fun listOpen(): AppResult<List<Dispute>>
}
