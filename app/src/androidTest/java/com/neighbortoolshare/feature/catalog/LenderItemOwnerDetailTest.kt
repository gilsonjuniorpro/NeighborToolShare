package com.neighbortoolshare.feature.catalog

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
class LenderItemOwnerDetailTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun shell_showsOwnerControls() {
        composeRule.setContent {
            NeighborToolShareTheme {
                LenderItemOwnerDetail(
                    item = ToolItemSummary(
                        id = "t1",
                        title = "Drill",
                        category = "drill",
                        neighborhoodLabel = "Greenwood",
                        dailyPriceMinor = 2500,
                        depositMinor = 8000,
                        currencyCode = "USD",
                        status = "published",
                    ),
                    onPause = {},
                    onArchive = {},
                    onPublish = {},
                )
            }
        }
        composeRule.onNodeWithText("Owner controls").assertIsDisplayed()
        composeRule.onNodeWithText("Pause listing").assertIsDisplayed()
    }
}
