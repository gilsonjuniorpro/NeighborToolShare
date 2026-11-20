package com.neighbortoolshare.core.navigation

import androidx.navigation.NavController
import com.neighbortoolshare.core.demo.domain.DemoProfile
import kotlinx.serialization.Serializable

@Serializable
data object ProfileSelectionRoute

@Serializable
data object BorrowerHubRoute

@Serializable
data object LenderHubRoute

@Serializable
data object AdminHubRoute

@Serializable
data object NeighborhoodHubRoute

@Serializable
data object SignInRoute

@Serializable
data class OtpRoute(
    val challengeId: String,
    val maskedDestination: String,
    val demoCodeHint: String,
)

@Serializable
data object ProfileRoute

@Serializable
data object AddressRoute

@Serializable
data object VerificationRoute

@Serializable
data object DiscoveryHomeRoute

@Serializable
data object SearchRoute

@Serializable
data object MapListRoute

@Serializable
data class ItemDetailRoute(val itemId: String)

@Serializable
data class BookingRequestRoute(val itemId: String)

@Serializable
data object BorrowerBookingsRoute

@Serializable
data object LenderBookingsRoute

@Serializable
data class PickupChecklistRoute(val bookingId: String)

@Serializable
data class ReturnChecklistRoute(val bookingId: String)

@Serializable
data class BookingDetailRoute(val bookingId: String)

@Serializable
data class DepositReleaseRoute(val bookingId: String)

@Serializable
data class OpenDisputeRoute(val bookingId: String)

@Serializable
data object AdminDisputeQueueRoute

@Serializable
data object WalletRoute

@Serializable
data class ChatRoute(val bookingId: String)

@Serializable
data object DemoOpsRoute

@Serializable
data object NotificationInboxRoute

@Serializable
data class ActiveLoanRoute(val bookingId: String)

@Serializable
data object NeighborhoodGroupsRoute

@Serializable
data object InventoryRoute

@Serializable
data object ItemEditorRoute

fun NavController.navigateToProfileHub(profile: DemoProfile) {
    val route = when (profile) {
        DemoProfile.BORROWER -> BorrowerHubRoute
        DemoProfile.LENDER -> LenderHubRoute
        DemoProfile.ADMIN -> AdminHubRoute
        DemoProfile.NEIGHBORHOOD -> NeighborhoodHubRoute
    }
    navigate(route) { launchSingleTop = true }
}
