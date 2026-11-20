package com.neighbortoolshare.feature.disputes

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class OpenDisputeScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun form_showsTitleAndSubmit() {
        composeRule.setContent {
            NeighborToolShareTheme {
                OpenDisputeScreen(
                    reason = "",
                    submitting = false,
                    errorMessage = null,
                    onReasonChange = {},
                    onSubmit = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Open dispute").assertIsDisplayed()
        composeRule.onNodeWithText("Submit dispute").assertIsDisplayed()
    }
}
