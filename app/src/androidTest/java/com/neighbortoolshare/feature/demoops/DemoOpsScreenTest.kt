package com.neighbortoolshare.feature.demoops

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DemoOpsScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun screen_showsTitleAndHappyPath() {
        composeRule.setContent {
            NeighborToolShareTheme {
                DemoOpsScreen(onBack = {})
            }
        }
        composeRule.onNodeWithText("Demo scenarios").assertIsDisplayed()
        composeRule.onNodeWithText("HAPPY_PATH").assertIsDisplayed()
    }
}
