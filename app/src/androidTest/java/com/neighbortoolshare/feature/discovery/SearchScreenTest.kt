package com.neighbortoolshare.feature.discovery

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.search.domain.SearchFilters
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SearchScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsMatchingTool() {
        val item = ToolItemSummary(
            id = "2",
            title = "Impact driver kit",
            category = "drill",
            neighborhoodLabel = "Oak Ave",
            dailyPriceMinor = 2200,
            depositMinor = 7000,
            currencyCode = "USD",
            status = "published",
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                SearchScreen(
                    query = "impact",
                    uiState = SearchUiState.Content(listOf(item), SearchFilters(query = "impact")),
                    onQueryChange = {},
                    onSearch = {},
                    onOpenItem = {},
                    onBack = {},
                    onRetry = {},
                )
            }
        }
        composeRule.onNodeWithText("Search tools").assertIsDisplayed()
        composeRule.onNodeWithText("Impact driver kit").assertIsDisplayed()
    }
}
