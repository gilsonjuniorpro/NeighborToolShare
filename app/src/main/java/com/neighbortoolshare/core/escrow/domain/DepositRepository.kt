package com.neighbortoolshare.core.escrow.domain

import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppResult

data class AuthorizeDepositRequest(
    val bookingId: String,
    val amount: Money,
    val idempotencyKey: String,
)

interface DepositRepository {
    suspend fun authorize(request: AuthorizeDepositRequest): AppResult<DepositHold>
    suspend fun getHold(bookingId: String): AppResult<DepositHold>
    suspend fun capture(bookingId: String, amount: Money): AppResult<DepositHold>
    suspend fun release(bookingId: String): AppResult<DepositHold>
}
