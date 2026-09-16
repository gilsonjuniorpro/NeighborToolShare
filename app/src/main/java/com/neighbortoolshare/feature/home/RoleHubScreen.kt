package com.neighbortoolshare.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.neighbortoolshare.R
import com.neighbortoolshare.core.demo.domain.DemoProfile
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun RoleHubRoute(
    profile: DemoProfile,
    onSwitchProfile: () -> Unit,
    onSignIn: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAddress: () -> Unit,
    onOpenVerification: () -> Unit,
    onOpenInventory: (() -> Unit)? = null,
    onOpenItemEditor: (() -> Unit)? = null,
    onOpenDiscovery: (() -> Unit)? = null,
    onOpenBookings: (() -> Unit)? = null,
    onOpenDisputes: (() -> Unit)? = null,
    onOpenWallet: (() -> Unit)? = null,
    onOpenDemoOps: (() -> Unit)? = null,
    onOpenNotifications: (() -> Unit)? = null,
    onOpenNeighborhoodGroups: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    viewModel: RoleHubViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    RoleHubScreen(
        profile = profile,
        signedInName = uiState.user?.displayName,
        onSwitchProfile = onSwitchProfile,
        onSignIn = onSignIn,
        onSignOut = viewModel::signOut,
        onOpenProfile = onOpenProfile,
        onOpenAddress = onOpenAddress,
        onOpenVerification = onOpenVerification,
        onOpenInventory = onOpenInventory,
        onOpenItemEditor = onOpenItemEditor,
        onOpenDiscovery = onOpenDiscovery,
        onOpenBookings = onOpenBookings,
        onOpenDisputes = onOpenDisputes,
        onOpenWallet = onOpenWallet,
        onOpenDemoOps = onOpenDemoOps,
        onOpenNotifications = onOpenNotifications,
        onOpenNeighborhoodGroups = onOpenNeighborhoodGroups,
        modifier = modifier,
    )
}

@Composable
fun RoleHubScreen(
    profile: DemoProfile,
    signedInName: String?,
    onSwitchProfile: () -> Unit,
    onSignIn: () -> Unit,
    onSignOut: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAddress: () -> Unit,
    onOpenVerification: () -> Unit,
    onOpenInventory: (() -> Unit)? = null,
    onOpenItemEditor: (() -> Unit)? = null,
    onOpenDiscovery: (() -> Unit)? = null,
    onOpenBookings: (() -> Unit)? = null,
    onOpenDisputes: (() -> Unit)? = null,
    onOpenWallet: (() -> Unit)? = null,
    onOpenDemoOps: (() -> Unit)? = null,
    onOpenNotifications: (() -> Unit)? = null,
    onOpenNeighborhoodGroups: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val title = when (profile) {
        DemoProfile.BORROWER -> stringResource(R.string.hub_borrower_title)
        DemoProfile.LENDER -> stringResource(R.string.hub_lender_title)
        DemoProfile.ADMIN -> stringResource(R.string.hub_admin_title)
        DemoProfile.NEIGHBORHOOD -> stringResource(R.string.hub_neighborhood_title)
    }
    val supporting = when (profile) {
        DemoProfile.BORROWER -> stringResource(R.string.hub_borrower_supporting)
        DemoProfile.LENDER -> stringResource(R.string.hub_lender_supporting)
        DemoProfile.ADMIN -> stringResource(R.string.hub_admin_supporting)
        DemoProfile.NEIGHBORHOOD -> stringResource(R.string.hub_neighborhood_supporting)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = supporting,
            style = MaterialTheme.typography.bodyLarge,
        )
        if (signedInName != null) {
            Text(
                text = stringResource(R.string.auth_signed_in_as, signedInName),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary,
            )
            PrimaryButton(
                text = stringResource(R.string.profile_open),
                onClick = onOpenProfile,
            )
            PrimaryButton(
                text = stringResource(R.string.address_open),
                onClick = onOpenAddress,
            )
            PrimaryButton(
                text = stringResource(R.string.verification_open),
                onClick = onOpenVerification,
            )
            if (onOpenInventory != null) {
                PrimaryButton(
                    text = stringResource(R.string.inventory_open),
                    onClick = onOpenInventory,
                )
            }
            if (onOpenItemEditor != null) {
                PrimaryButton(
                    text = stringResource(R.string.item_editor_open),
                    onClick = onOpenItemEditor,
                )
            }
            PrimaryButton(
                text = stringResource(R.string.auth_sign_out),
                onClick = onSignOut,
            )
        } else {
            Text(
                text = stringResource(R.string.auth_guest_mode),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            PrimaryButton(
                text = stringResource(R.string.auth_sign_in_cta),
                onClick = onSignIn,
            )
        }
        if (onOpenDiscovery != null) {
            PrimaryButton(
                text = stringResource(R.string.discovery_open),
                onClick = onOpenDiscovery,
            )
        }
        if (onOpenBookings != null) {
            PrimaryButton(
                text = stringResource(
                    if (profile == DemoProfile.LENDER) {
                        R.string.lender_bookings_open
                    } else {
                        R.string.borrower_bookings_open
                    },
                ),
                onClick = onOpenBookings,
            )
        }
        if (onOpenDisputes != null) {
            PrimaryButton(
                text = stringResource(R.string.admin_disputes_open),
                onClick = onOpenDisputes,
            )
        }
        if (onOpenWallet != null) {
            PrimaryButton(
                text = stringResource(R.string.wallet_open),
                onClick = onOpenWallet,
            )
        }
        if (onOpenDemoOps != null) {
            PrimaryButton(
                text = stringResource(R.string.demo_ops_open),
                onClick = onOpenDemoOps,
            )
        }
        if (onOpenNotifications != null) {
            PrimaryButton(
                text = stringResource(R.string.notifications_open),
                onClick = onOpenNotifications,
            )
        }
        PrimaryButton(
            text = stringResource(R.string.action_switch_demo_profile),
            onClick = onSwitchProfile,
        )
    }
}
