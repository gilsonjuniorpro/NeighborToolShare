package com.neighbortoolshare.feature.home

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
class RoleHubScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun guest_showsSignInCta() {
        var signedInClicked = false
        composeRule.setContent {
            NeighborToolShareTheme {
                RoleHubScreen(
                    profile = DemoProfile.BORROWER,
                    signedInName = null,
                    onSwitchProfile = {},
                    onSignIn = { signedInClicked = true },
                    onSignOut = {},
                    onOpenProfile = {},
                    onOpenAddress = {},
                    onOpenVerification = {},
                )
            }
        }
        composeRule.onNodeWithText("Borrower experience").assertIsDisplayed()
        composeRule.onNodeWithText("Sign in").performClick()
        assertThat(signedInClicked).isTrue()
    }
}
