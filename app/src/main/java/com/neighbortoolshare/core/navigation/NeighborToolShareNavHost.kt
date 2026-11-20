package com.neighbortoolshare.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.neighbortoolshare.core.demo.DemoSessionViewModel
import com.neighbortoolshare.core.demo.domain.DemoProfile
import com.neighbortoolshare.feature.address.AddressRoute as AddressScreenRoute
import com.neighbortoolshare.feature.auth.OtpRoute as OtpScreenRoute
import com.neighbortoolshare.feature.auth.SignInRoute as SignInScreenRoute
import com.neighbortoolshare.feature.catalog.InventoryRoute as InventoryScreenRoute
import com.neighbortoolshare.feature.discovery.DiscoveryHomeRoute as DiscoveryHomeScreenRoute
import com.neighbortoolshare.feature.discovery.SearchRoute as SearchScreenRoute
import com.neighbortoolshare.feature.discovery.MapListTwinScreen
import com.neighbortoolshare.feature.discovery.SearchViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.neighbortoolshare.feature.discovery.SearchUiState
import com.neighbortoolshare.feature.discovery.ItemDetailRoute as ItemDetailScreenRoute
import com.neighbortoolshare.feature.booking.BookingRequestRoute as BookingRequestScreenRoute
import com.neighbortoolshare.feature.booking.BorrowerBookingsRoute as BorrowerBookingsScreenRoute
import com.neighbortoolshare.feature.booking.LenderBookingsRoute as LenderBookingsScreenRoute
import com.neighbortoolshare.feature.booking.ActiveLoanRoute as ActiveLoanScreenRoute
import com.neighbortoolshare.feature.booking.BookingDetailRoute as BookingDetailScreenRoute
import com.neighbortoolshare.feature.checklist.PickupChecklistRoute as PickupChecklistScreenRoute
import com.neighbortoolshare.feature.checklist.ReturnChecklistRoute as ReturnChecklistScreenRoute
import com.neighbortoolshare.feature.escrow.DepositReleaseRoute as DepositReleaseScreenRoute
import com.neighbortoolshare.feature.disputes.OpenDisputeRoute as OpenDisputeScreenRoute
import com.neighbortoolshare.feature.disputes.AdminDisputeQueueRoute as AdminDisputeQueueScreenRoute
import com.neighbortoolshare.feature.wallet.WalletRoute as WalletScreenRoute
import com.neighbortoolshare.feature.chat.ChatRoute as ChatScreenRoute
import com.neighbortoolshare.feature.demoops.DemoOpsRoute as DemoOpsScreenRoute
import com.neighbortoolshare.feature.neighborhood.NeighborhoodGroupsRoute as NeighborhoodGroupsScreenRoute
import com.neighbortoolshare.feature.notifications.NotificationInboxRoute as NotificationInboxScreenRoute
import com.neighbortoolshare.feature.catalog.ItemEditorRoute as ItemEditorScreenRoute
import com.neighbortoolshare.feature.home.RoleHubRoute
import com.neighbortoolshare.feature.profile.ProfileRoute as ProfileScreenRoute
import com.neighbortoolshare.feature.profileselection.ProfileSelectionRoute as ProfileSelectionScreenRoute
import com.neighbortoolshare.feature.verification.VerificationRoute as VerificationScreenRoute

@Composable
fun NeighborToolShareNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    sessionViewModel: DemoSessionViewModel = hiltViewModel(),
) {
    val sessionState by sessionViewModel.uiState.collectAsStateWithLifecycle()
    var didRestoreNavigation by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(sessionState.isLoading, sessionState.activeProfile, didRestoreNavigation) {
        if (sessionState.isLoading || didRestoreNavigation) return@LaunchedEffect
        val profile = sessionState.activeProfile ?: return@LaunchedEffect
        navController.navigateToProfileHub(profile)
        didRestoreNavigation = true
    }

    fun navigateToProfile(profile: DemoProfile) {
        didRestoreNavigation = true
        navController.navigateToProfileHub(profile)
    }

    fun switchProfile() {
        sessionViewModel.clearProfile()
        didRestoreNavigation = true
        navController.navigate(ProfileSelectionRoute) {
            popUpTo(ProfileSelectionRoute) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    fun openSignIn() {
        navController.navigate(SignInRoute)
    }

    NavHost(
        navController = navController,
        startDestination = ProfileSelectionRoute,
        modifier = modifier,
    ) {
        composable<ProfileSelectionRoute> {
            ProfileSelectionScreenRoute(onProfileChosen = ::navigateToProfile)
        }
        composable<BorrowerHubRoute> {
            RoleHubRoute(
                profile = DemoProfile.BORROWER,
                onSwitchProfile = ::switchProfile,
                onSignIn = ::openSignIn,
                onOpenProfile = { navController.navigate(ProfileRoute) },
                onOpenAddress = { navController.navigate(AddressRoute) },
                onOpenVerification = { navController.navigate(VerificationRoute) },
                onOpenInventory = null,
                onOpenItemEditor = null,
                onOpenDiscovery = { navController.navigate(DiscoveryHomeRoute) },
                onOpenBookings = { navController.navigate(BorrowerBookingsRoute) },
                onOpenNotifications = { navController.navigate(NotificationInboxRoute) },
            )
        }
        composable<LenderHubRoute> {
            RoleHubRoute(
                profile = DemoProfile.LENDER,
                onSwitchProfile = ::switchProfile,
                onSignIn = ::openSignIn,
                onOpenProfile = { navController.navigate(ProfileRoute) },
                onOpenAddress = { navController.navigate(AddressRoute) },
                onOpenVerification = { navController.navigate(VerificationRoute) },
                onOpenInventory = { navController.navigate(InventoryRoute) },
                onOpenItemEditor = { navController.navigate(ItemEditorRoute) },
                onOpenBookings = { navController.navigate(LenderBookingsRoute) },
                onOpenWallet = { navController.navigate(WalletRoute) },
                onOpenNotifications = { navController.navigate(NotificationInboxRoute) },
            )
        }
        composable<AdminHubRoute> {
            RoleHubRoute(
                profile = DemoProfile.ADMIN,
                onSwitchProfile = ::switchProfile,
                onSignIn = ::openSignIn,
                onOpenProfile = { navController.navigate(ProfileRoute) },
                onOpenAddress = { navController.navigate(AddressRoute) },
                onOpenVerification = { navController.navigate(VerificationRoute) },
                onOpenInventory = null,
                onOpenItemEditor = null,
                onOpenDisputes = { navController.navigate(AdminDisputeQueueRoute) },
                onOpenDemoOps = { navController.navigate(DemoOpsRoute) },
                onOpenNotifications = { navController.navigate(NotificationInboxRoute) },
            )
        }
        composable<NeighborhoodHubRoute> {
            RoleHubRoute(
                profile = DemoProfile.NEIGHBORHOOD,
                onSwitchProfile = ::switchProfile,
                onSignIn = ::openSignIn,
                onOpenProfile = { navController.navigate(ProfileRoute) },
                onOpenAddress = { navController.navigate(AddressRoute) },
                onOpenVerification = { navController.navigate(VerificationRoute) },
                onOpenInventory = null,
                onOpenItemEditor = null,
                onOpenDiscovery = { navController.navigate(DiscoveryHomeRoute) },
                onOpenNotifications = { navController.navigate(NotificationInboxRoute) },
                onOpenNeighborhoodGroups = { navController.navigate(NeighborhoodGroupsRoute) },
            )
        }
        composable<SignInRoute> {
            SignInScreenRoute(
                onOtpRequested = { challenge ->
                    navController.navigate(
                        OtpRoute(
                            challengeId = challenge.challengeId,
                            maskedDestination = challenge.maskedDestination,
                            demoCodeHint = challenge.demoCodeHint,
                        ),
                    )
                },
                onBack = { navController.popBackStack() },
            )
        }
        composable<OtpRoute> {
            OtpScreenRoute(
                onSignedIn = {
                    navController.popBackStack(SignInRoute, inclusive = true)
                },
                onBack = { navController.popBackStack() },
            )
        }
        composable<ProfileRoute> {
            ProfileScreenRoute(
                onBack = { navController.popBackStack() },
                onSignIn = ::openSignIn,
            )
        }
        composable<AddressRoute> {
            AddressScreenRoute(
                onBack = { navController.popBackStack() },
                onSignIn = ::openSignIn,
            )
        }
        composable<VerificationRoute> {
            VerificationScreenRoute(
                onBack = { navController.popBackStack() },
                onSignIn = ::openSignIn,
            )
        }
        composable<DiscoveryHomeRoute> {
            DiscoveryHomeScreenRoute(
                onBack = { navController.popBackStack() },
                onOpenItem = { itemId -> navController.navigate(ItemDetailRoute(itemId)) },
                onOpenSearch = { navController.navigate(SearchRoute) },
                onOpenMapList = { navController.navigate(MapListRoute) },
            )
        }
        composable<SearchRoute> {
            SearchScreenRoute(
                onBack = { navController.popBackStack() },
                onOpenItem = { itemId -> navController.navigate(ItemDetailRoute(itemId)) },
            )
        }
        composable<MapListRoute> {
            val searchViewModel: SearchViewModel = hiltViewModel()
            val searchState by searchViewModel.uiState.collectAsStateWithLifecycle()
            androidx.compose.runtime.LaunchedEffect(Unit) { searchViewModel.search() }
            val items = (searchState as? SearchUiState.Content)?.items.orEmpty()
            MapListTwinScreen(
                items = items,
                onOpenItem = { itemId -> navController.navigate(ItemDetailRoute(itemId)) },
                onBack = { navController.popBackStack() },
            )
        }
        composable<ItemDetailRoute> {
            ItemDetailScreenRoute(
                onBack = { navController.popBackStack() },
                onRequestBooking = { itemId -> navController.navigate(BookingRequestRoute(itemId)) },
            )
        }
        composable<BookingRequestRoute> {
            BookingRequestScreenRoute(
                onBack = { navController.popBackStack() },
            )
        }
        composable<BorrowerBookingsRoute> {
            BorrowerBookingsScreenRoute(
                onBack = { navController.popBackStack() },
                onSignIn = ::openSignIn,
                onOpenBooking = { id -> navController.navigate(BookingDetailRoute(id)) },
            )
        }
        composable<LenderBookingsRoute> {
            LenderBookingsScreenRoute(
                onBack = { navController.popBackStack() },
                onSignIn = ::openSignIn,
                onOpenBooking = { id -> navController.navigate(BookingDetailRoute(id)) },
            )
        }
        composable<BookingDetailRoute> {
            BookingDetailScreenRoute(
                onBack = { navController.popBackStack() },
                onOpenPickup = { id -> navController.navigate(PickupChecklistRoute(id)) },
                onOpenReturn = { id -> navController.navigate(ReturnChecklistRoute(id)) },
                onOpenDeposit = { id -> navController.navigate(DepositReleaseRoute(id)) },
                onOpenDispute = { id -> navController.navigate(OpenDisputeRoute(id)) },
                onOpenChat = { id -> navController.navigate(ChatRoute(id)) },
                onOpenActiveLoan = { id -> navController.navigate(ActiveLoanRoute(id)) },
            )
        }
        composable<PickupChecklistRoute> {
            PickupChecklistScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<ReturnChecklistRoute> {
            ReturnChecklistScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<DepositReleaseRoute> {
            DepositReleaseScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<OpenDisputeRoute> {
            OpenDisputeScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<AdminDisputeQueueRoute> {
            AdminDisputeQueueScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<WalletRoute> {
            WalletScreenRoute(
                onBack = { navController.popBackStack() },
                onSignIn = ::openSignIn,
            )
        }
        composable<ChatRoute> {
            ChatScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<ActiveLoanRoute> {
            ActiveLoanScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<DemoOpsRoute> {
            DemoOpsScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<NotificationInboxRoute> {
            NotificationInboxScreenRoute(
                onBack = { navController.popBackStack() },
                onSignIn = ::openSignIn,
            )
        }
        composable<NeighborhoodGroupsRoute> {
            NeighborhoodGroupsScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<InventoryRoute> {
            InventoryScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<ItemEditorRoute> {
            ItemEditorScreenRoute(onBack = { navController.popBackStack() })
        }
    }
}
