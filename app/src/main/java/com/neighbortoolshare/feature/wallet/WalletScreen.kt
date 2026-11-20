package com.neighbortoolshare.feature.wallet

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
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton
import com.neighbortoolshare.core.wallet.domain.WalletBalance

@Composable
fun WalletRoute(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    viewModel: WalletViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        WalletUiState.Loading -> LoadingContent(stringResource(R.string.wallet_loading))
        WalletUiState.SignedOut -> Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = stringResource(R.string.wallet_signed_out))
            PrimaryButton(text = stringResource(R.string.auth_sign_in_cta), onClick = onSignIn)
            PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
        }
        is WalletUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is WalletUiState.Content -> WalletScreen(
            balance = state.balance,
            busy = state.busy,
            errorMessage = state.errorMessage,
            onRequestPayout = viewModel::requestPayout,
            onBack = onBack,
        )
    }
}

@Composable
fun WalletScreen(
    balance: WalletBalance,
    busy: Boolean,
    errorMessage: String?,
    onRequestPayout: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.wallet_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.wallet_available))
        MoneyText(money = balance.available)
        Text(text = stringResource(R.string.wallet_pending))
        MoneyText(money = balance.pendingPayout)
        if (errorMessage != null) Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        PrimaryButton(
            text = stringResource(R.string.wallet_request_payout),
            onClick = onRequestPayout,
            enabled = !busy && balance.available.isPositive(),
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
