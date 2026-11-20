package com.neighbortoolshare.feature.notifications

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.notifications.domain.AppNotification
import com.neighbortoolshare.core.notifications.domain.NotificationKind
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import java.time.Instant
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NotificationInboxScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsTitleAndMarkRead() {
        composeRule.setContent {
            NeighborToolShareTheme {
                NotificationInboxScreen(
                    items = listOf(
                        AppNotification(
                            id = "n1",
                            userId = "u1",
                            kind = NotificationKind.BOOKING_UPDATE,
                            title = "Booking confirmed",
                            body = "Your drill is ready.",
                            createdAt = Instant.parse("2026-08-01T12:00:00Z"),
                            read = false,
                        ),
                    ),
                    onMarkRead = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Notifications").assertIsDisplayed()
        composeRule.onNodeWithText("Mark as read").assertIsDisplayed()
    }
}
