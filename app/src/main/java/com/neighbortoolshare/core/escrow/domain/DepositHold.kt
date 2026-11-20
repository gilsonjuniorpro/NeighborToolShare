package com.neighbortoolshare.core.escrow.domain

import com.neighbortoolshare.core.money.Money
import java.time.Instant

data class DepositHold(
    val id: String,
    val bookingId: String,
    val amount: Money,
    val status: DepositStatus,
    val authorizedAt: Instant,
    val idempotencyKey: String,
    val retainedAmount: Money = Money.zero(amount.currencyCode),
)
