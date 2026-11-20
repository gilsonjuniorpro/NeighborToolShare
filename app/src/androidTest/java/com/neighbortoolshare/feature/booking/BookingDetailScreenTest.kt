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
class BookingDetailScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun confirmed_showsReadyAction() {
        val booking = Booking(
            id = "booking-9",
            itemId = "tool-1",
            borrowerUserId = "user-ava",
            lenderUserId = "user-marcus",
            status = BookingStatus.CONFIRMED,
            startAt = Instant.parse("2026-08-24T12:00:00Z"),
            endAt = Instant.parse("2026-08-25T12:00:00Z"),
            rentalTotal = Money.usd(2500),
            platformFee = Money.usd(300),
            depositAmount = Money.usd(8000),
            idempotencyKey = "idem-9",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                BookingDetailScreen(
                    booking = booking,
                    busy = false,
                    actionError = null,
                    onReady = {},
                    onStart = {},
                    onReturnPending = {},
                    onComplete = {},
                    onOpenPickup = {},
                    onOpenReturn = {},
                    onOpenDeposit = {},
                    onOpenDispute = {},
                    onOpenChat = {},
                    onOpenActiveLoan = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Booking detail").assertIsDisplayed()
        composeRule.onNodeWithText("Mark ready for pickup").assertIsDisplayed()
    }
}
