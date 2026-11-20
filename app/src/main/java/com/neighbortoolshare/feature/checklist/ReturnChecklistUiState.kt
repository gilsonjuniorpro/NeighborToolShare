package com.neighbortoolshare.feature.checklist

import com.neighbortoolshare.core.checklist.domain.ChecklistPhotoSlot
import com.neighbortoolshare.core.checklist.domain.ReturnChecklist

sealed interface ReturnChecklistUiState {
    data object Loading : ReturnChecklistUiState
    data class Ready(
        val checklist: ReturnChecklist,
        val missingSlots: Set<ChecklistPhotoSlot>,
        val saving: Boolean = false,
        val errorMessage: String? = null,
    ) : ReturnChecklistUiState
    data class Error(val message: String) : ReturnChecklistUiState
}
