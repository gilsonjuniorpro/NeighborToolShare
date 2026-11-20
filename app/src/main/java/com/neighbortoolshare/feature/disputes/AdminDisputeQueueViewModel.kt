package com.neighbortoolshare.feature.disputes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.disputes.domain.DisputeEvidenceRepository
import com.neighbortoolshare.core.disputes.domain.DisputeRepository
import com.neighbortoolshare.core.disputes.domain.DisputeStatus
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminDisputeQueueViewModel @Inject constructor(
    private val disputeRepository: DisputeRepository,
    private val disputeEvidenceRepository: DisputeEvidenceRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<AdminDisputeQueueUiState>(AdminDisputeQueueUiState.Loading)
    val uiState: StateFlow<AdminDisputeQueueUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = AdminDisputeQueueUiState.Loading
            when (val result = disputeRepository.listOpen()) {
                is AppResult.Success -> {
                    _uiState.value = if (result.value.isEmpty()) {
                        AdminDisputeQueueUiState.Empty
                    } else {
                        val labels = result.value.associate { dispute ->
                            dispute.id to disputeEvidenceRepository.listForDispute(dispute.id).map { it.label }
                        }
                        AdminDisputeQueueUiState.Content(result.value, evidenceLabels = labels)
                    }
                }
                is AppResult.Failure -> _uiState.value = AdminDisputeQueueUiState.Error(result.error.message)
            }
        }
    }

    fun decide(disputeId: String) {
        viewModelScope.launch {
            when (val result = disputeRepository.transition(disputeId, DisputeStatus.DECIDED)) {
                is AppResult.Success -> refresh()
                is AppResult.Failure -> {
                    val current = _uiState.value
                    if (current is AdminDisputeQueueUiState.Content) {
                        _uiState.value = current.copy(errorMessage = result.error.message)
                    } else {
                        _uiState.value = AdminDisputeQueueUiState.Error(result.error.message)
                    }
                }
            }
        }
    }
}
