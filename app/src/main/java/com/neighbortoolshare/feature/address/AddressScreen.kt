package com.neighbortoolshare.feature.address

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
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
fun AddressRoute(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    viewModel: AddressViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when {
        uiState.isLoading -> LoadingContent(stringResource(R.string.address_loading))
        uiState.requiresSignIn -> Column(
            Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(stringResource(R.string.address_sign_in_required), style = MaterialTheme.typography.headlineMedium)
            PrimaryButton(stringResource(R.string.auth_sign_in_cta), onSignIn)
            PrimaryButton(stringResource(R.string.action_back), onBack)
        }
        else -> AddressScreen(
            uiState = uiState,
            onSelectPin = viewModel::onSelectPin,
            onSave = viewModel::onSaveSelected,
            onBack = onBack,
        )
    }
}

@Composable
fun AddressScreen(
    uiState: AddressUiState,
    onSelectPin: (com.neighbortoolshare.core.address.domain.Address) -> Unit,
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
            text = stringResource(R.string.address_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.address_supporting))
        Text(text = stringResource(R.string.address_pins_label), style = MaterialTheme.typography.titleMedium)
        uiState.pinOptions.forEach { pin ->
            FilterChip(
                selected = uiState.selectedPinId == pin.id,
                onClick = { onSelectPin(pin) },
                label = { Text("${pin.label} · ${pin.city}") },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        uiState.previewNeighborhood?.let {
            Text(text = stringResource(R.string.address_public_preview, it))
        }
        if (uiState.previewExactHidden) {
            Text(
                text = stringResource(R.string.address_exact_hidden),
                color = MaterialTheme.colorScheme.secondary,
            )
        }
        if (uiState.savedAddresses.isNotEmpty()) {
            Text(text = stringResource(R.string.address_saved_label), style = MaterialTheme.typography.titleMedium)
            uiState.savedAddresses.forEach { saved ->
                Text(text = "${saved.neighborhoodLabel}, ${saved.city}")
            }
        }
        uiState.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        if (uiState.saved) {
            Text(stringResource(R.string.address_saved), color = MaterialTheme.colorScheme.secondary)
        }
        PrimaryButton(text = stringResource(R.string.address_save), onClick = onSave)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
