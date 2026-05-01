package com.neighbortoolshare.feature.verification

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.auth.domain.VerificationLevel
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VerificationScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun idCta_invokesCallback() {
        var clicked = false
        composeRule.setContent {
            NeighborToolShareTheme {
                VerificationScreen(
                    uiState = VerificationUiState(
                        isLoading = false,
                        level = VerificationLevel.ADDRESS_VERIFIED,
                        canAccessHighRisk = false,
                    ),
                    onVerifyAddress = {},
                    onVerifyId = { clicked = true },
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Trust verification").assertIsDisplayed()
        composeRule.onNodeWithText("Simulate ID verification").performClick()
        assertThat(clicked).isTrue()
    }
}
