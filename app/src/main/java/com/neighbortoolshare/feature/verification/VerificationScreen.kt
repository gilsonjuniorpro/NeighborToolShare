package com.neighbortoolshare.feature.verification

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
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun VerificationRoute(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    viewModel: VerificationViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when {
        uiState.isLoading || uiState.isSubmitting ->
            LoadingContent(stringResource(R.string.verification_loading))
        uiState.requiresSignIn -> Column(
            Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(stringResource(R.string.verification_sign_in_required), style = MaterialTheme.typography.headlineMedium)
            PrimaryButton(stringResource(R.string.auth_sign_in_cta), onSignIn)
            PrimaryButton(stringResource(R.string.action_back), onBack)
        }
        else -> VerificationScreen(
            uiState = uiState,
            onVerifyAddress = viewModel::verifyAddress,
            onVerifyId = viewModel::verifyId,
            onBack = onBack,
        )
    }
}

@Composable
fun VerificationScreen(
    uiState: VerificationUiState,
    onVerifyAddress: () -> Unit,
    onVerifyId: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.verification_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.verification_level, uiState.level.name))
        Text(
            text = if (uiState.canAccessHighRisk) {
                stringResource(R.string.verification_high_risk_unlocked)
            } else {
                stringResource(R.string.verification_high_risk_locked)
            },
        )
        PrimaryButton(text = stringResource(R.string.verification_address_cta), onClick = onVerifyAddress)
        PrimaryButton(text = stringResource(R.string.verification_id_cta), onClick = onVerifyId)
        if (uiState.updated) {
            Text(stringResource(R.string.verification_updated), color = MaterialTheme.colorScheme.secondary)
        }
        uiState.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
