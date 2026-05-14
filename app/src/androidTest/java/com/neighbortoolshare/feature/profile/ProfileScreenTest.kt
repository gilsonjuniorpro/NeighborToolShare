package com.neighbortoolshare.feature.profile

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
class ProfileScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun save_invokesCallback() {
        var saved = false
        composeRule.setContent {
            NeighborToolShareTheme {
                ProfileScreen(
                    uiState = ProfileUiState(
                        isLoading = false,
                        displayName = "Ava",
                        verificationLabel = "ID_VERIFIED",
                    ),
                    onDisplayNameChange = {},
                    onBioChange = {},
                    onLanguageSelected = {},
                    onRadiusChange = {},
                    onSave = { saved = true },
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Your profile").assertIsDisplayed()
        composeRule.onNodeWithText("Save profile").performClick()
        assertThat(saved).isTrue()
    }
}
