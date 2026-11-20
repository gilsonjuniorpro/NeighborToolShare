package com.neighbortoolshare.feature.auth

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class OtpScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun verify_invokesCallbackForSixDigitCode() {
        var verified = false
        composeRule.setContent {
            NeighborToolShareTheme {
                OtpScreen(
                    uiState = OtpUiState(
                        challengeId = "otp-1",
                        maskedDestination = "av***@neighbor.demo",
                        demoCodeHint = "123456",
                        code = "123456",
                    ),
                    onCodeChange = {},
                    onVerify = { verified = true },
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Enter code").assertIsDisplayed()
        composeRule.onNodeWithText("Verify and continue").performClick()
        assertThat(verified).isTrue()
    }
}
