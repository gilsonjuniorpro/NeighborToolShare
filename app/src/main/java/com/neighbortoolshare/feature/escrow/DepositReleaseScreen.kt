package com.neighbortoolshare.feature.escrow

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
import com.neighbortoolshare.core.escrow.domain.DepositHold
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun DepositReleaseRoute(
    onBack: () -> Unit,
    viewModel: DepositReleaseViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        DepositReleaseUiState.Loading -> LoadingContent(stringResource(R.string.deposit_release_loading))
        is DepositReleaseUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is DepositReleaseUiState.Ready -> DepositReleaseScreen(
            hold = state.hold,
            busy = state.busy,
            errorMessage = state.errorMessage,
            onRelease = viewModel::release,
            onRetainHalf = viewModel::retainHalf,
            onBack = onBack,
        )
    }
}

@Composable
fun DepositReleaseScreen(
    hold: DepositHold,
    busy: Boolean,
    errorMessage: String?,
    onRelease: () -> Unit,
    onRetainHalf: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.deposit_release_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.deposit_release_status, hold.status.name))
        MoneyText(money = hold.amount)
        if (errorMessage != null) Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        PrimaryButton(
            text = stringResource(R.string.deposit_release_action),
            onClick = onRelease,
            enabled = !busy,
        )
        PrimaryButton(
            text = stringResource(R.string.deposit_retain_half_action),
            onClick = onRetainHalf,
            enabled = !busy,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
