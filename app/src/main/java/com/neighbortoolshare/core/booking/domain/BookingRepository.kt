package com.neighbortoolshare.core.booking.domain

import com.neighbortoolshare.core.result.AppResult
import java.time.Instant

data class CreateBookingRequest(
    val itemId: String,
    val borrowerUserId: String,
    val lenderUserId: String,
    val startAt: Instant,
    val endAt: Instant,
    val dailyPriceMinor: Long,
    val depositMinor: Long,
    val currencyCode: String = "USD",
    val idempotencyKey: String,
    val messageToLender: String = "",
)

interface BookingRepository {
    suspend fun createBooking(request: CreateBookingRequest): AppResult<Booking>
    suspend fun getBooking(bookingId: String): AppResult<Booking>
    suspend fun listBookingsForBorrower(userId: String): AppResult<List<Booking>>
    suspend fun listBookingsForLender(userId: String): AppResult<List<Booking>>
    suspend fun transition(bookingId: String, to: BookingStatus): AppResult<Booking>
    suspend fun extendBooking(request: ExtendBookingRequest): AppResult<Booking>
}
