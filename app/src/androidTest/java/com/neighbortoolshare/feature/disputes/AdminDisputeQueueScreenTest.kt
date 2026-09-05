package com.neighbortoolshare.feature.disputes

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.disputes.domain.Dispute
import com.neighbortoolshare.core.disputes.domain.DisputeStatus
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import java.time.Instant
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AdminDisputeQueueScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsTitleAndDecide() {
        composeRule.setContent {
            NeighborToolShareTheme {
                AdminDisputeQueueScreen(
                    disputes = listOf(
                        Dispute(
                            id = "d1",
                            bookingId = "b1",
                            openedByUserId = "u1",
                            reason = "Scratch on housing",
                            status = DisputeStatus.OPEN,
                            openedAt = Instant.parse("2026-08-01T12:00:00Z"),
                        ),
                    ),
                    errorMessage = null,
                    onDecide = {},
                    onBack = {},
                    onRetry = {},
                )
            }
        }
        composeRule.onNodeWithText("Dispute queue").assertIsDisplayed()
        composeRule.onNodeWithText("Mark decided").assertIsDisplayed()
    }
}
