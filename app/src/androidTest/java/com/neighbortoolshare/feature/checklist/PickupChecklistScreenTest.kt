package com.neighbortoolshare.feature.checklist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.checklist.domain.PickupChecklist
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PickupChecklistScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun ready_showsSaveCta() {
        composeRule.setContent {
            NeighborToolShareTheme {
                PickupChecklistScreen(
                    checklist = PickupChecklist("booking-1"),
                    missingSlots = emptySet(),
                    saving = false,
                    errorMessage = null,
                    onAddPhoto = {},
                    onToggleBorrower = {},
                    onToggleLender = {},
                    onSave = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Pickup checklist").assertIsDisplayed()
        composeRule.onNodeWithText("Save checklist").assertIsDisplayed()
    }
}
