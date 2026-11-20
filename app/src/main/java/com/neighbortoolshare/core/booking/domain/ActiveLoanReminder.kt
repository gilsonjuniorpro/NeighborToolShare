package com.neighbortoolshare.core.booking.domain

import java.time.Duration
import java.time.Instant

data class ActiveLoanReminder(
    val bookingId: String,
    val endsAt: Instant,
    val overdue: Boolean,
    val hoursRemaining: Long,
)

object ActiveLoanReminderFactory {
    fun from(booking: Booking, now: Instant = Instant.now()): ActiveLoanReminder? {
        if (booking.status != BookingStatus.ACTIVE) return null
        val overdue = OverdueDetector.isOverdue(booking, now)
        val hours = Duration.between(now, booking.endAt).toHours()
        return ActiveLoanReminder(
            bookingId = booking.id,
            endsAt = booking.endAt,
            overdue = overdue,
            hoursRemaining = hours,
        )
    }
}
