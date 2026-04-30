package com.neighbortoolshare.feature.catalog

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
class ItemEditorScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun saveDraft_invokesCallback() {
        var saved = false
        composeRule.setContent {
            NeighborToolShareTheme {
                ItemEditorScreen(
                    uiState = ItemEditorUiState(title = "Drill", photoCount = 2),
                    onTitleChange = {},
                    onDailyPriceChange = {},
                    onCategoryChange = {},
                    onPhotoCountChange = {},
                    onSave = { saved = true },
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Tool editor").assertIsDisplayed()
        composeRule.onNodeWithText("Save draft").performClick()
        assertThat(saved).isTrue()
    }
}
