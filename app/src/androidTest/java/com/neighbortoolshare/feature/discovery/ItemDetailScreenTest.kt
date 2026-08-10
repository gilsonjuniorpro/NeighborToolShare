package com.neighbortoolshare.feature.discovery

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
class ItemDetailScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsTitleAndBookingCta() {
        val item = ToolItemSummary(
            id = "3",
            title = "Pressure washer",
            category = "cleaner",
            neighborhoodLabel = "Pine Rd",
            dailyPriceMinor = 3500,
            depositMinor = 10000,
            currencyCode = "USD",
            status = "published",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                ItemDetailScreen(
                    item = item,
                    isFavorite = false,
                    onToggleFavorite = {},
                    onNotifyWhenAvailable = {},
                    notifyMessage = null,
                    onBack = {},
                    onRequestBooking = {},
                )
            }
        }
        composeRule.onNodeWithText("Pressure washer").assertIsDisplayed()
        composeRule.onNodeWithText("Request booking").assertIsDisplayed()
    }
}
