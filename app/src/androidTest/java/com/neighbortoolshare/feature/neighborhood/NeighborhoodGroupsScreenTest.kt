package com.neighbortoolshare.feature.neighborhood

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.neighborhood.domain.NeighborhoodGroup
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NeighborhoodGroupsScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsTitleAndGroupName() {
        composeRule.setContent {
            NeighborToolShareTheme {
                NeighborhoodGroupsScreen(
                    groups = listOf(
                        NeighborhoodGroup(
                            id = "ng1",
                            name = "Riverside Tool Circle",
                            cityLabel = "Riverside",
                            memberCount = 48,
                            trustHint = "Strong return rates",
                        ),
                    ),
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Neighborhood groups").assertIsDisplayed()
        composeRule.onNodeWithText("Riverside Tool Circle").assertIsDisplayed()
    }
}
