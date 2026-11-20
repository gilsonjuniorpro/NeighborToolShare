package com.neighbortoolshare.feature.neighborhood

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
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
import com.neighbortoolshare.core.neighborhood.domain.NeighborhoodGroup
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun NeighborhoodGroupsRoute(
    onBack: () -> Unit,
    viewModel: NeighborhoodHubViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        NeighborhoodHubUiState.Loading -> LoadingContent(stringResource(R.string.neighborhood_groups_loading))
        NeighborhoodHubUiState.Empty -> Column(Modifier.fillMaxSize()) {
            EmptyContent(
                title = stringResource(R.string.neighborhood_groups_empty_title),
                supporting = stringResource(R.string.neighborhood_groups_empty_supporting),
            )
            PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack, modifier = Modifier.padding(24.dp))
        }
        is NeighborhoodHubUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is NeighborhoodHubUiState.Content -> NeighborhoodGroupsScreen(
            groups = state.groups,
            onBack = onBack,
        )
    }
}

@Composable
fun NeighborhoodGroupsScreen(
    groups: List<NeighborhoodGroup>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.neighborhood_groups_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        groups.forEach { group ->
            Text(text = group.name, style = MaterialTheme.typography.titleMedium)
            Text(text = stringResource(R.string.neighborhood_groups_meta, group.cityLabel, group.memberCount))
            Text(text = group.trustHint, color = MaterialTheme.colorScheme.onSurfaceVariant)
            HorizontalDivider()
        }
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
