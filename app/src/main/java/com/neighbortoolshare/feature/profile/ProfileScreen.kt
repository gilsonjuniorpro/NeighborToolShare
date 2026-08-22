package com.neighbortoolshare.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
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

private val languageOptions = listOf("en", "pt-BR", "es", "fr")

@Composable
fun ProfileRoute(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when {
        uiState.isLoading || uiState.isSaving -> {
            LoadingContent(contentDescription = stringResource(R.string.profile_loading))
        }
        uiState.requiresSignIn -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = stringResource(R.string.profile_sign_in_required_title),
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(text = stringResource(R.string.profile_sign_in_required_supporting))
                PrimaryButton(text = stringResource(R.string.auth_sign_in_cta), onClick = onSignIn)
                PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
            }
        }
        else -> ProfileScreen(
            uiState = uiState,
            onDisplayNameChange = viewModel::onDisplayNameChange,
            onBioChange = viewModel::onBioChange,
            onLanguageSelected = viewModel::onLanguageSelected,
            onRadiusChange = viewModel::onRadiusChange,
            onSave = viewModel::onSave,
            onBack = onBack,
        )
    }
}

@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onDisplayNameChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onLanguageSelected: (String) -> Unit,
    onRadiusChange: (Int) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.profile_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = stringResource(R.string.profile_verification, uiState.verificationLabel),
            style = MaterialTheme.typography.bodyLarge,
        )
        if (uiState.reputationLabel.isNotBlank()) {
            val parts = uiState.reputationLabel.split("|")
            val band = parts.getOrNull(0).orEmpty()
            val score = parts.getOrNull(1)?.toDoubleOrNull() ?: 0.0
            Text(
                text = stringResource(R.string.profile_reputation, band, score),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        OutlinedTextField(
            value = uiState.displayName,
            onValueChange = onDisplayNameChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.profile_name_label)) },
            singleLine = true,
        )
        OutlinedTextField(
            value = uiState.bio,
            onValueChange = onBioChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.profile_bio_label)) },
            minLines = 3,
        )
        Text(text = stringResource(R.string.profile_language_label))
        languageOptions.forEach { tag ->
            FilterChip(
                selected = uiState.languageTag == tag,
                onClick = { onLanguageSelected(tag) },
                label = { Text(tag) },
            )
        }
        Text(text = stringResource(R.string.profile_radius_label, uiState.searchRadiusKm))
        Slider(
            value = uiState.searchRadiusKm.toFloat(),
            onValueChange = { onRadiusChange(it.toInt().coerceIn(1, 25)) },
            valueRange = 1f..25f,
            steps = 23,
        )
        uiState.errorMessage?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }
        if (uiState.saved) {
            Text(
                text = stringResource(R.string.profile_saved),
                color = MaterialTheme.colorScheme.secondary,
            )
        }
        PrimaryButton(text = stringResource(R.string.profile_save), onClick = onSave)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
