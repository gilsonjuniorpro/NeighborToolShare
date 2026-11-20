package com.neighbortoolshare.feature.discovery

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.search.domain.HomeSection
import com.neighbortoolshare.core.search.domain.HomeSectionType
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DiscoveryHomeScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsSectionAndToolTitle() {
        val item = ToolItemSummary(
            id = "1",
            title = "Neighborhood ladder",
            category = "ladder",
            neighborhoodLabel = "Maple St",
            dailyPriceMinor = 1500,
            depositMinor = 4000,
            currencyCode = "USD",
            status = "published",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                DiscoveryHomeScreen(
                    sections = listOf(HomeSection(HomeSectionType.NEAR_YOU, listOf(item))),
                    onOpenItem = {},
                    onOpenSearch = {},
                    onOpenMapList = {},
                    onBack = {},
                    onRetry = {},
                )
            }
        }
        composeRule.onNodeWithText("Near you").assertIsDisplayed()
        composeRule.onNodeWithText("Neighborhood ladder").assertIsDisplayed()
    }
}
