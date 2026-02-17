package com.neighbortoolshare.feature.profileselection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun ProfileSelectionRoute(
    onProfileChosen: (DemoProfile) -> Unit,
    viewModel: ProfileSelectionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    if (uiState.isRestoring) {
        LoadingContent(contentDescription = stringResource(R.string.demo_restoring))
        return
    }

    ProfileSelectionScreen(
        uiState = uiState,
        onProfileClick = { profile ->
            viewModel.onProfileSelected(profile)
            onProfileChosen(profile)
        },
        onRestoreDemo = viewModel::onRestoreDemo,
    )
}

@Composable
fun ProfileSelectionScreen(
    uiState: ProfileSelectionUiState,
    onProfileClick: (DemoProfile) -> Unit,
    onRestoreDemo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = stringResource(R.string.demo_profile_headline),
            style = MaterialTheme.typography.headlineSmall,
        )
        Text(
            text = stringResource(R.string.demo_profile_supporting),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(
            onClick = onRestoreDemo,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(R.string.action_restore_demo))
        }
        when {
            uiState.restoreSucceeded == true -> Text(
                text = stringResource(R.string.demo_restore_success),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary,
            )
            uiState.restoreErrorMessage != null -> Text(
                text = uiState.restoreErrorMessage,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error,
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        DemoProfile.entries.forEach { profile ->
            PrimaryButton(
                text = profileLabel(profile),
                onClick = { onProfileClick(profile) },
            )
        }
    }
}

@Composable
private fun profileLabel(profile: DemoProfile): String = when (profile) {
    DemoProfile.BORROWER -> stringResource(R.string.demo_profile_borrower)
    DemoProfile.LENDER -> stringResource(R.string.demo_profile_lender)
    DemoProfile.ADMIN -> stringResource(R.string.demo_profile_admin)
    DemoProfile.NEIGHBORHOOD -> stringResource(R.string.demo_profile_neighborhood)
}
