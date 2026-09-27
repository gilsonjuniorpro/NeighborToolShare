package com.neighbortoolshare.feature.catalog

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AvailabilityCalendarShellTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun shell_showsAvailabilityTitle() {
        composeRule.setContent {
            NeighborToolShareTheme {
                AvailabilityCalendarShell(
                    itemTitle = "Cordless drill",
                    availableDaysLabel = "Fri-Sun",
                )
            }
        }
        composeRule.onNodeWithText("Availability").assertIsDisplayed()
        composeRule.onNodeWithText("Item: Cordless drill").assertIsDisplayed()
    }
}
