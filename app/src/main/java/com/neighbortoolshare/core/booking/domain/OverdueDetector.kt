package com.neighbortoolshare.core.booking.domain

import java.time.Instant

object OverdueDetector {
    fun isOverdue(booking: Booking, now: Instant = Instant.now()): Boolean =
        booking.status == BookingStatus.ACTIVE && now.isAfter(booking.endAt)
}
