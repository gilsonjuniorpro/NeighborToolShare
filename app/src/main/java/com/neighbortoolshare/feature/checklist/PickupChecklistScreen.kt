package com.neighbortoolshare.feature.checklist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.neighbortoolshare.core.checklist.domain.ChecklistPhotoSlot
import com.neighbortoolshare.core.checklist.domain.PickupChecklist
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun PickupChecklistRoute(
    onBack: () -> Unit,
    viewModel: PickupChecklistViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        PickupChecklistUiState.Loading -> LoadingContent(stringResource(R.string.pickup_checklist_loading))
        is PickupChecklistUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is PickupChecklistUiState.Ready -> PickupChecklistScreen(
            checklist = state.checklist,
            missingSlots = state.missingSlots,
            saving = state.saving,
            errorMessage = state.errorMessage,
            onAddPhoto = viewModel::addDemoPhoto,
            onToggleBorrower = viewModel::toggleBorrowerConfirmed,
            onToggleLender = viewModel::toggleLenderConfirmed,
            onSave = viewModel::save,
            onBack = onBack,
        )
    }
}

@Composable
fun PickupChecklistScreen(
    checklist: PickupChecklist,
    missingSlots: Set<ChecklistPhotoSlot>,
    saving: Boolean,
    errorMessage: String?,
    onAddPhoto: (ChecklistPhotoSlot) -> Unit,
    onToggleBorrower: () -> Unit,
    onToggleLender: () -> Unit,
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
            text = stringResource(R.string.pickup_checklist_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        if (missingSlots.isNotEmpty()) {
            Text(
                text = stringResource(
                    R.string.pickup_checklist_missing,
                    missingSlots.joinToString { it.name },
                ),
                color = MaterialTheme.colorScheme.error,
            )
        } else if (checklist.isComplete()) {
            Text(text = stringResource(R.string.pickup_checklist_complete))
        }
        ChecklistPhotoSlot.entries
            .filter { it != ChecklistPhotoSlot.DAMAGE_CLOSEUP }
            .forEach { slot ->
                PrimaryButton(
                    text = stringResource(R.string.pickup_checklist_add_photo, slot.name),
                    onClick = { onAddPhoto(slot) },
                    enabled = !saving,
                )
            }
        PrimaryButton(
            text = stringResource(R.string.pickup_checklist_borrower_confirm),
            onClick = onToggleBorrower,
            enabled = !saving,
        )
        PrimaryButton(
            text = stringResource(R.string.pickup_checklist_lender_confirm),
            onClick = onToggleLender,
            enabled = !saving,
        )
        if (errorMessage != null) {
            Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        }
        PrimaryButton(
            text = stringResource(R.string.pickup_checklist_save),
            onClick = onSave,
            enabled = !saving,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
