package com.neighbortoolshare.core.booking

import com.neighbortoolshare.core.booking.domain.ActiveLoanReminderFactory
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.money.Money
import java.time.Instant
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ActiveLoanReminderFactoryTest {
    private fun booking(status: BookingStatus, endAt: Instant) = Booking(
        id = "b1",
        itemId = "i1",
        borrowerUserId = "u1",
        lenderUserId = "u2",
        status = status,
        startAt = Instant.parse("2026-09-01T10:00:00Z"),
        endAt = endAt,
        rentalTotal = Money.usd(3000),
        platformFee = Money.usd(300),
        depositAmount = Money.usd(5000),
        idempotencyKey = "k1",
    )

    @Test
    fun null_when_not_active() {
        assertNull(
            ActiveLoanReminderFactory.from(
                booking(BookingStatus.CONFIRMED, Instant.parse("2026-09-10T10:00:00Z")),
                Instant.parse("2026-09-05T10:00:00Z"),
            ),
        )
    }

    @Test
    fun overdue_when_past_end() {
        val reminder = ActiveLoanReminderFactory.from(
            booking(BookingStatus.ACTIVE, Instant.parse("2026-09-02T10:00:00Z")),
            Instant.parse("2026-09-05T10:00:00Z"),
        )
        assertNotNull(reminder)
        assertTrue(reminder!!.overdue)
        assertEquals("b1", reminder.bookingId)
    }
}
