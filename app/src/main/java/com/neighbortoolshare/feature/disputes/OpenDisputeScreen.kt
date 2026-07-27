package com.neighbortoolshare.feature.disputes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun OpenDisputeRoute(
    onBack: () -> Unit,
    viewModel: OpenDisputeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        is OpenDisputeUiState.Success -> OpenDisputeSuccessScreen(dispute = state.dispute, onBack = onBack)
        is OpenDisputeUiState.Form -> OpenDisputeScreen(
            reason = state.reason,
            submitting = state.submitting,
            errorMessage = state.errorMessage,
            onReasonChange = viewModel::onReasonChange,
            onSubmit = viewModel::submit,
            onBack = onBack,
        )
    }
}

@Composable
fun OpenDisputeScreen(
    reason: String,
    submitting: Boolean,
    errorMessage: String?,
    onReasonChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.open_dispute_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        OutlinedTextField(
            value = reason,
            onValueChange = onReasonChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.open_dispute_reason_label)) },
            enabled = !submitting,
        )
        if (errorMessage != null) Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        PrimaryButton(
            text = stringResource(R.string.open_dispute_submit),
            onClick = onSubmit,
            enabled = !submitting,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}

@Composable
fun OpenDisputeSuccessScreen(dispute: Dispute, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        EmptyContent(
            title = stringResource(R.string.open_dispute_success_title),
            supporting = stringResource(R.string.open_dispute_success_supporting),
        )
        Text(text = dispute.id)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
