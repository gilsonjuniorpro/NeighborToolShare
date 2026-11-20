package com.neighbortoolshare.core.booking

import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.booking.domain.ExtendBookingRules
import com.neighbortoolshare.core.money.Money
import java.time.Instant
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExtendBookingRulesTest {
    private val booking = Booking(
        id = "b1",
        itemId = "i1",
        borrowerUserId = "borrower",
        lenderUserId = "lender",
        status = BookingStatus.ACTIVE,
        startAt = Instant.parse("2026-09-01T10:00:00Z"),
        endAt = Instant.parse("2026-09-03T10:00:00Z"),
        rentalTotal = Money.usd(3000),
        platformFee = Money.usd(300),
        depositAmount = Money.usd(5000),
        idempotencyKey = "k1",
    )

    @Test
    fun borrower_can_extend_past_end() {
        assertTrue(
            ExtendBookingRules.canRequest(
                booking,
                Instant.parse("2026-09-05T10:00:00Z"),
                "borrower",
            ),
        )
    }

    @Test
    fun lender_cannot_extend() {
        assertFalse(
            ExtendBookingRules.canRequest(
                booking,
                Instant.parse("2026-09-05T10:00:00Z"),
                "lender",
            ),
        )
    }
}
