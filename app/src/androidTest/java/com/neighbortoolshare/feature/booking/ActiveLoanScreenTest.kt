package com.neighbortoolshare.feature.booking

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.booking.domain.ActiveLoanReminder
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import java.time.Instant
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ActiveLoanScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsExtendCta() {
        composeRule.setContent {
            NeighborToolShareTheme {
                ActiveLoanScreen(
                    booking = Booking(
                        id = "b1",
                        itemId = "i1",
                        borrowerUserId = "u1",
                        lenderUserId = "u2",
                        status = BookingStatus.ACTIVE,
                        startAt = Instant.parse("2026-09-01T10:00:00Z"),
                        endAt = Instant.parse("2026-09-10T10:00:00Z"),
                        rentalTotal = Money.usd(3000),
                        platformFee = Money.usd(300),
                        depositAmount = Money.usd(5000),
                        idempotencyKey = "k1",
                    ),
                    reminder = ActiveLoanReminder(
                        bookingId = "b1",
                        endsAt = Instant.parse("2026-09-10T10:00:00Z"),
                        overdue = false,
                        hoursRemaining = 48,
                    ),
                    busy = false,
                    actionError = null,
                    extendSuccess = false,
                    onExtend = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Active loan").assertIsDisplayed()
        composeRule.onNodeWithText("Extend by 1 day").assertIsDisplayed()
    }
}
