package com.neighbortoolshare.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.neighbortoolshare.R
import com.neighbortoolshare.core.demo.domain.DemoProfile
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun RoleHubRoute(
    profile: DemoProfile,
    onSwitchProfile: () -> Unit,
    modifier: Modifier = Modifier,
) {
    RoleHubScreen(
        profile = profile,
        onSwitchProfile = onSwitchProfile,
        modifier = modifier,
    )
}

@Composable
fun RoleHubScreen(
    profile: DemoProfile,
    onSwitchProfile: () -> Unit,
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
        PrimaryButton(
            text = stringResource(R.string.action_switch_demo_profile),
            onClick = onSwitchProfile,
        )
    }
}
