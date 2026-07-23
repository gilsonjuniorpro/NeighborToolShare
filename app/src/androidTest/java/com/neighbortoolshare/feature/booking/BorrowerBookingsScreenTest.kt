package com.neighbortoolshare.feature.booking

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.time.Instant

@RunWith(AndroidJUnit4::class)
class BorrowerBookingsScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsBookingRow() {
        val booking = Booking(
            id = "booking-42",
            itemId = "tool-1",
            borrowerUserId = "user-ava",
            lenderUserId = "user-marcus",
            status = BookingStatus.PENDING,
            startAt = Instant.parse("2026-06-20T12:00:00Z"),
            endAt = Instant.parse("2026-06-22T12:00:00Z"),
            rentalTotal = Money.usd(5000),
            platformFee = Money.usd(600),
            depositAmount = Money.usd(8000),
            idempotencyKey = "idem-42",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                BorrowerBookingsScreen(
                    bookings = listOf(booking),
                    onOpenBooking = {},
                    onBack = {},
                    onRetry = {},
                )
            }
        }
        composeRule.onNodeWithText("My bookings").assertIsDisplayed()
        composeRule.onNodeWithText("booking-42 · PENDING").assertIsDisplayed()
    }
}
