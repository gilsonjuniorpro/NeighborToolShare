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
import com.neighbortoolshare.core.checklist.domain.ReturnChecklist
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun ReturnChecklistRoute(
    onBack: () -> Unit,
    viewModel: ReturnChecklistViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        ReturnChecklistUiState.Loading -> LoadingContent(stringResource(R.string.return_checklist_loading))
        is ReturnChecklistUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is ReturnChecklistUiState.Ready -> ReturnChecklistScreen(
            checklist = state.checklist,
            missingSlots = state.missingSlots,
            saving = state.saving,
            errorMessage = state.errorMessage,
            onAddPhoto = viewModel::addDemoPhoto,
            onToggleDamage = viewModel::toggleDamageReported,
            onToggleBorrower = viewModel::toggleBorrowerConfirmed,
            onToggleLender = viewModel::toggleLenderConfirmed,
            onSave = viewModel::save,
            onBack = onBack,
        )
    }
}

@Composable
fun ReturnChecklistScreen(
    checklist: ReturnChecklist,
    missingSlots: Set<ChecklistPhotoSlot>,
    saving: Boolean,
    errorMessage: String?,
    onAddPhoto: (ChecklistPhotoSlot) -> Unit,
    onToggleDamage: () -> Unit,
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
            text = stringResource(R.string.return_checklist_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        if (checklist.isComplete()) {
            Text(text = stringResource(R.string.return_checklist_complete))
        } else if (missingSlots.isNotEmpty()) {
            Text(
                text = stringResource(
                    R.string.pickup_checklist_missing,
                    missingSlots.joinToString { it.name },
                ),
                color = MaterialTheme.colorScheme.error,
            )
        }
        ChecklistPhotoSlot.entries.forEach { slot ->
            if (slot == ChecklistPhotoSlot.DAMAGE_CLOSEUP && !checklist.damageReported) return@forEach
            PrimaryButton(
                text = stringResource(R.string.pickup_checklist_add_photo, slot.name),
                onClick = { onAddPhoto(slot) },
                enabled = !saving,
            )
        }
        PrimaryButton(
            text = stringResource(R.string.return_checklist_damage),
            onClick = onToggleDamage,
            enabled = !saving,
        )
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
            text = stringResource(R.string.return_checklist_save),
            onClick = onSave,
            enabled = !saving,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
