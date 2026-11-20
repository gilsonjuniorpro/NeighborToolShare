package com.neighbortoolshare.feature.profileselection

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.demo.domain.DemoProfile
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileSelectionScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun readyState_showsProfiles() {
        composeRule.setContent {
            NeighborToolShareTheme {
                ProfileSelectionScreen(
                    uiState = ProfileSelectionUiState(),
                    onProfileClick = {},
                    onRestoreDemo = {},
                )
            }
        }
        composeRule.onNodeWithText("Choose a demo profile").assertIsDisplayed()
        composeRule.onNodeWithText("Borrower").assertIsDisplayed()
        composeRule.onNodeWithText("Lender").assertIsDisplayed()
    }

    @Test
    fun lenderClick_invokesCallback() {
        var selected: DemoProfile? = null
        composeRule.setContent {
            NeighborToolShareTheme {
                ProfileSelectionScreen(
                    uiState = ProfileSelectionUiState(),
                    onProfileClick = { selected = it },
                    onRestoreDemo = {},
                )
            }
        }
        composeRule.onNodeWithText("Lender").performClick()
        assertThat(selected).isEqualTo(DemoProfile.LENDER)
    }
}
