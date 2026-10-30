package com.neighbortoolshare.feature.discovery

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SearchCategoryChipsTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun idle_showsAnyCategoryChip() {
        composeRule.setContent {
            NeighborToolShareTheme {
                SearchScreen(
                    query = "",
                    category = null,
                    uiState = SearchUiState.Idle,
                    onQueryChange = {},
                    onCategoryChange = {},
                    onSearch = {},
                    onOpenItem = {},
                    onBack = {},
                    onRetry = {},
                )
            }
        }
        composeRule.onNodeWithText("Any category").assertIsDisplayed()
        composeRule.onNodeWithText("Drill").assertIsDisplayed()
    }
}
