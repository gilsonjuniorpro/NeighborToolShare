package com.neighbortoolshare.core.booking

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.booking.domain.OverdueDetector
import com.neighbortoolshare.core.money.Money
import org.junit.Test
import java.time.Instant

class OverdueDetectorTest {
    @Test
    fun activePastEnd_isOverdue() {
        val booking = sample(BookingStatus.ACTIVE)
        assertThat(
            OverdueDetector.isOverdue(booking, Instant.parse("2026-08-20T12:00:00Z")),
        ).isTrue()
    }

    @Test
    fun confirmed_isNotOverdue() {
        val booking = sample(BookingStatus.CONFIRMED)
        assertThat(
            OverdueDetector.isOverdue(booking, Instant.parse("2026-08-20T12:00:00Z")),
        ).isFalse()
    }

    private fun sample(status: BookingStatus) = Booking(
        id = "b1",
        itemId = "t1",
        borrowerUserId = "u1",
        lenderUserId = "u2",
        status = status,
        startAt = Instant.parse("2026-08-10T12:00:00Z"),
        endAt = Instant.parse("2026-08-12T12:00:00Z"),
        rentalTotal = Money.usd(5000),
        platformFee = Money.usd(600),
        depositAmount = Money.usd(8000),
        idempotencyKey = "k1",
    )
}
