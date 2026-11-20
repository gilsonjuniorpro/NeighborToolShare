package com.neighbortoolshare.feature.checklist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.checklist.domain.ReturnChecklist
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ReturnChecklistScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun ready_showsDamageCta() {
        composeRule.setContent {
            NeighborToolShareTheme {
                ReturnChecklistScreen(
                    checklist = ReturnChecklist("booking-1"),
                    missingSlots = emptySet(),
                    saving = false,
                    errorMessage = null,
                    onAddPhoto = {},
                    onToggleDamage = {},
                    onToggleBorrower = {},
                    onToggleLender = {},
                    onSave = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Return checklist").assertIsDisplayed()
        composeRule.onNodeWithText("Report damage").assertIsDisplayed()
    }
}
