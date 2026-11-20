package com.neighbortoolshare.feature.checklist

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.checklist.domain.ChecklistPhoto
import com.neighbortoolshare.core.checklist.domain.ChecklistPhotoSlot
import com.neighbortoolshare.core.checklist.domain.ChecklistRepository
import com.neighbortoolshare.core.checklist.domain.ChecklistRules
import com.neighbortoolshare.core.navigation.ReturnChecklistRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReturnChecklistViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val checklistRepository: ChecklistRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<ReturnChecklistRoute>()
    private val _uiState = MutableStateFlow<ReturnChecklistUiState>(ReturnChecklistUiState.Loading)
    val uiState: StateFlow<ReturnChecklistUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ReturnChecklistUiState.Loading
            when (val result = checklistRepository.getReturn(route.bookingId)) {
                is AppResult.Success -> emitReady(result.value)
                is AppResult.Failure -> _uiState.value = ReturnChecklistUiState.Error(result.error.message)
            }
        }
    }

    fun addDemoPhoto(slot: ChecklistPhotoSlot) {
        val current = _uiState.value as? ReturnChecklistUiState.Ready ?: return
        val photos = current.checklist.photos.filterNot { it.slot == slot } +
            ChecklistPhoto(slot, "demo-${slot.name.lowercase()}")
        emitReady(current.checklist.copy(photos = photos))
    }

    fun toggleDamageReported() {
        val current = _uiState.value as? ReturnChecklistUiState.Ready ?: return
        emitReady(current.checklist.copy(damageReported = !current.checklist.damageReported))
    }

    fun toggleBorrowerConfirmed() {
        val current = _uiState.value as? ReturnChecklistUiState.Ready ?: return
        emitReady(current.checklist.copy(borrowerConfirmed = !current.checklist.borrowerConfirmed))
    }

    fun toggleLenderConfirmed() {
        val current = _uiState.value as? ReturnChecklistUiState.Ready ?: return
        emitReady(current.checklist.copy(lenderConfirmed = !current.checklist.lenderConfirmed))
    }

    fun save() {
        val current = _uiState.value as? ReturnChecklistUiState.Ready ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(saving = true, errorMessage = null)
            when (val result = checklistRepository.saveReturn(current.checklist)) {
                is AppResult.Success -> emitReady(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(saving = false, errorMessage = result.error.message)
                }
            }
        }
    }

    private fun emitReady(checklist: com.neighbortoolshare.core.checklist.domain.ReturnChecklist) {
        val required = if (checklist.damageReported) {
            ChecklistRules.RETURN_REQUIRED
        } else {
            ChecklistRules.PICKUP_REQUIRED
        }
        _uiState.value = ReturnChecklistUiState.Ready(
            checklist = checklist,
            missingSlots = ChecklistRules.missingSlots(checklist.photos, required),
        )
    }
}
