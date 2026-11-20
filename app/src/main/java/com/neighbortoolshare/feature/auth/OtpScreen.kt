package com.neighbortoolshare.feature.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.neighbortoolshare.R
import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun OtpRoute(
    onSignedIn: (User) -> Unit,
    onBack: () -> Unit,
    viewModel: OtpViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.signedInUser) {
        uiState.signedInUser?.let(onSignedIn)
    }

    if (uiState.isSubmitting) {
        LoadingContent(contentDescription = stringResource(R.string.auth_verifying_otp))
        return
    }

    OtpScreen(
        uiState = uiState,
        onCodeChange = viewModel::onCodeChange,
        onVerify = viewModel::onVerify,
        onBack = onBack,
    )
}

@Composable
fun OtpScreen(
    uiState: OtpUiState,
    onCodeChange: (String) -> Unit,
    onVerify: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.auth_otp_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = stringResource(R.string.auth_otp_supporting, uiState.maskedDestination),
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = stringResource(R.string.auth_otp_demo_hint, uiState.demoCodeHint),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary,
        )
        OutlinedTextField(
            value = uiState.code,
            onValueChange = onCodeChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.auth_otp_label)) },
            singleLine = true,
        )
        uiState.errorMessage?.let { message ->
            Text(text = message, color = MaterialTheme.colorScheme.error)
        }
        PrimaryButton(
            text = stringResource(R.string.auth_verify_otp),
            onClick = onVerify,
            enabled = uiState.code.length == 6,
        )
        PrimaryButton(
            text = stringResource(R.string.action_back),
            onClick = onBack,
        )
    }
}
