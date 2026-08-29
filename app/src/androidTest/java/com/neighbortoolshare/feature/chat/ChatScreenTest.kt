package com.neighbortoolshare.feature.chat

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ChatScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun empty_showsTitleAndSend() {
        composeRule.setContent {
            NeighborToolShareTheme {
                ChatScreen(
                    messages = emptyList(),
                    draft = "",
                    sending = false,
                    errorMessage = null,
                    onDraftChange = {},
                    onSend = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Booking chat").assertIsDisplayed()
        composeRule.onNodeWithText("Send").assertIsDisplayed()
    }
}
