package com.neighbortoolshare.feature.checklist

import com.neighbortoolshare.core.checklist.domain.ChecklistPhotoSlot
import com.neighbortoolshare.core.checklist.domain.PickupChecklist

sealed interface PickupChecklistUiState {
    data object Loading : PickupChecklistUiState
    data class Ready(
        val checklist: PickupChecklist,
        val missingSlots: Set<ChecklistPhotoSlot>,
        val saving: Boolean = false,
        val errorMessage: String? = null,
    ) : PickupChecklistUiState
    data class Error(val message: String) : PickupChecklistUiState
}
