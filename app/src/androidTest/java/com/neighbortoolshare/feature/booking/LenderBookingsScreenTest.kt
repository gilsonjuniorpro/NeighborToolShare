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
class LenderBookingsScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun pending_showsConfirmCta() {
        val booking = Booking(
            id = "booking-77",
            itemId = "tool-9",
            borrowerUserId = "user-ava",
            lenderUserId = "user-marcus",
            status = BookingStatus.PENDING,
            startAt = Instant.parse("2026-06-24T12:00:00Z"),
            endAt = Instant.parse("2026-06-25T12:00:00Z"),
            rentalTotal = Money.usd(2500),
            platformFee = Money.usd(300),
            depositAmount = Money.usd(7000),
            idempotencyKey = "idem-77",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                LenderBookingsScreen(
                    bookings = listOf(booking),
                    onConfirm = {},
                    onOpenBooking = {},
                    onBack = {},
                    onRetry = {},
                )
            }
        }
        composeRule.onNodeWithText("Incoming bookings").assertIsDisplayed()
        composeRule.onNodeWithText("Confirm booking").assertIsDisplayed()
    }
}
