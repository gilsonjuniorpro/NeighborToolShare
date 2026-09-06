package com.neighbortoolshare.core.booking.domain

import java.time.Instant

data class ExtendBookingRequest(
    val bookingId: String,
    val newEndAt: Instant,
    val requesterUserId: String,
)

object ExtendBookingRules {
    fun canRequest(booking: Booking, newEndAt: Instant, requesterUserId: String): Boolean {
        if (booking.borrowerUserId != requesterUserId) return false
        if (booking.status != BookingStatus.ACTIVE) return false
        return newEndAt.isAfter(booking.endAt)
    }
}
