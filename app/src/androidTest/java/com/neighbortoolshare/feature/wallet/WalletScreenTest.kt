package com.neighbortoolshare.feature.wallet

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.wallet.domain.WalletBalance
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WalletScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun content_showsAvailableBalanceLabel() {
        composeRule.setContent {
            NeighborToolShareTheme {
                WalletScreen(
                    balance = WalletBalance("user-marcus", Money.usd(12500), Money.usd(0)),
                    busy = false,
                    errorMessage = null,
                    onRequestPayout = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Lender wallet").assertIsDisplayed()
        composeRule.onNodeWithText("Available").assertIsDisplayed()
    }
}
