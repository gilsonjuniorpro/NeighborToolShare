package com.neighbortoolshare.feature.profile

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileReputationScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsReputationLabel() {
        composeRule.setContent {
            NeighborToolShareTheme {
                ProfileScreen(
                    uiState = ProfileUiState(
                        isLoading = false,
                        displayName = "Marcus",
                        verificationLabel = "ID_VERIFIED",
                        reputationLabel = "TRUSTED|4.5",
                    ),
                    onDisplayNameChange = {},
                    onBioChange = {},
                    onLanguageSelected = {},
                    onRadiusChange = {},
                    onSave = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Reputation: TRUSTED (4.5)").assertIsDisplayed()
    }
}
