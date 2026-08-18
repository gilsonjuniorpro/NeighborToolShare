package com.neighbortoolshare.feature.catalog

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class InventoryScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsToolTitle() {
        val item = ToolItemSummary(
            id = "1",
            title = "Cordless hammer drill",
            category = "drill",
            neighborhoodLabel = "Greenwood Ave",
            dailyPriceMinor = 2500,
            depositMinor = 8000,
            currencyCode = "USD",
            status = "published",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                InventoryScreen(
                    items = listOf(item),
                    dailyPrice = { Money.usd(it.dailyPriceMinor) },
                    deposit = { Money.usd(it.depositMinor) },
                    onPause = {},
                    onArchive = {},
                    onPublish = {},
                    onBack = {},
                    onRetry = {},
                )
            }
        }
        composeRule.onNodeWithText("Lender inventory").assertIsDisplayed()
        composeRule.onNodeWithText("Cordless hammer drill").assertIsDisplayed()
    }
}
