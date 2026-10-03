package com.neighbortoolshare.feature.escrow

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.escrow.domain.DepositHold
import com.neighbortoolshare.core.escrow.domain.DepositStatus
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import java.time.Instant
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DepositReleaseScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun ready_showsReleaseCta() {
        composeRule.setContent {
            NeighborToolShareTheme {
                DepositReleaseScreen(
                    hold = DepositHold(
                        id = "dep1",
                        bookingId = "b1",
                        amount = Money.usd(5000),
                        status = DepositStatus.AUTHORIZED,
                        authorizedAt = Instant.parse("2026-08-01T12:00:00Z"),
                        idempotencyKey = "idem-1",
                    ),
                    busy = false,
                    errorMessage = null,
                    onRelease = {},
                    onRetainHalf = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Deposit release").assertIsDisplayed()
        composeRule.onNodeWithText("Release deposit").assertIsDisplayed()
    }
}
