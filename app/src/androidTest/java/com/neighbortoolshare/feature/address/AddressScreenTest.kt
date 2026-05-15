package com.neighbortoolshare.feature.address

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.neighbortoolshare.androidtest.createNeighborToolShareComposeRule
import com.neighbortoolshare.core.address.domain.Address
import com.neighbortoolshare.ui.theme.NeighborToolShareTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AddressScreenTest {
    @get:Rule
    val composeRule = createNeighborToolShareComposeRule()

    @Test
    fun showsExactStreetHiddenCopy() {
        val pin = Address(
            id = "pin-1",
            label = "Greenwood Ave",
            streetLine = "214 Greenwood Ave",
            neighborhoodLabel = "Greenwood Ave",
            city = "Brooklyn",
            latitude = 40.0,
            longitude = -73.0,
        )
        composeRule.setContent {
            NeighborToolShareTheme {
                AddressScreen(
                    uiState = AddressUiState(
                        isLoading = false,
                        pinOptions = listOf(pin),
                        selectedPinId = pin.id,
                        previewNeighborhood = "Greenwood Ave, Brooklyn",
                        previewExactHidden = true,
                    ),
                    onSelectPin = {},
                    onSave = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Neighborhood address").assertIsDisplayed()
        composeRule.onNodeWithText("Exact street is hidden until booking confirmation.").assertIsDisplayed()
    }
}
