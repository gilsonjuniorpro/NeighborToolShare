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
class SignInScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun submit_invokesCallbackWhenIdentifierPresent() {
        var submitted = false
        composeRule.setContent {
            NeighborToolShareTheme {
                SignInScreen(
                    uiState = SignInUiState(identifier = "ava@neighbor.demo"),
                    onIdentifierChange = {},
                    onSubmit = { submitted = true },
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Sign in").assertIsDisplayed()
        composeRule.onNodeWithText("Send code").performClick()
        assertThat(submitted).isTrue()
    }
}
