package com.neighbortoolshare.core.booking.domain

import com.neighbortoolshare.core.money.Money
import java.time.Instant

data class Booking(
    val id: String,
    val itemId: String,
    val borrowerUserId: String,
    val lenderUserId: String,
    val status: BookingStatus,
    val startAt: Instant,
    val endAt: Instant,
    val rentalTotal: Money,
    val platformFee: Money,
    val depositAmount: Money,
    val idempotencyKey: String,
    val messageToLender: String = "",
)
