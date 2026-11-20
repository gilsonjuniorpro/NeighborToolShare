package com.neighbortoolshare.feature.disputes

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
import com.neighbortoolshare.core.disputes.domain.Dispute
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun AdminDisputeQueueRoute(
    onBack: () -> Unit,
    viewModel: AdminDisputeQueueViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        AdminDisputeQueueUiState.Loading -> LoadingContent(stringResource(R.string.admin_disputes_loading))
        AdminDisputeQueueUiState.Empty -> Column(Modifier.fillMaxSize()) {
            EmptyContent(
                title = stringResource(R.string.admin_disputes_empty_title),
                supporting = stringResource(R.string.admin_disputes_empty_supporting),
            )
            PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack, modifier = Modifier.padding(24.dp))
        }
        is AdminDisputeQueueUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is AdminDisputeQueueUiState.Content -> AdminDisputeQueueScreen(
            disputes = state.disputes,
            evidenceLabels = state.evidenceLabels,
            errorMessage = state.errorMessage,
            onDecide = viewModel::decide,
            onBack = onBack,
            onRetry = viewModel::refresh,
        )
    }
}

@Composable
fun AdminDisputeQueueScreen(
    disputes: List<Dispute>,
    evidenceLabels: Map<String, List<String>> = emptyMap(),
    errorMessage: String?,
    onDecide: (String) -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.admin_disputes_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        if (errorMessage != null) Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        disputes.forEach { dispute ->
            Text(
                text = stringResource(R.string.admin_disputes_row, dispute.id, dispute.status.name),
                style = MaterialTheme.typography.titleMedium,
            )
            Text(text = dispute.reason)
            evidenceLabels[dispute.id].orEmpty().forEach { label ->
                Text(text = stringResource(R.string.admin_disputes_evidence, label), color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            PrimaryButton(text = stringResource(R.string.admin_disputes_decide), onClick = { onDecide(dispute.id) })
            HorizontalDivider()
        }
        PrimaryButton(text = stringResource(R.string.action_retry), onClick = onRetry)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
