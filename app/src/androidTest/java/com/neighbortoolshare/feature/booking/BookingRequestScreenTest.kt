package com.neighbortoolshare.feature.booking

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookingRequestScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun ready_showsToolAndSubmit() {
        val item = ToolItemSummary(
            id = "9",
            title = "Tile saw",
            category = "saw",
            neighborhoodLabel = "Cedar Ln",
            dailyPriceMinor = 4000,
            depositMinor = 12000,
            currencyCode = "USD",
            status = "published",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                BookingRequestScreen(
                    item = item,
                    message = "",
                    submitting = false,
                    errorMessage = null,
                    onMessageChange = {},
                    onSubmit = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Tile saw").assertIsDisplayed()
        composeRule.onNodeWithText("Send request").assertIsDisplayed()
    }
}
