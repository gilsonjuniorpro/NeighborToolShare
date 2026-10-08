package com.neighbortoolshare.feature.disputes

import com.neighbortoolshare.core.disputes.domain.Dispute

sealed interface AdminDisputeQueueUiState {
    data object Loading : AdminDisputeQueueUiState
    data object Empty : AdminDisputeQueueUiState
    data class Error(val message: String) : AdminDisputeQueueUiState
    data class Content(
        val disputes: List<Dispute>,
        val evidenceLabels: Map<String, List<String>> = emptyMap(),
        val errorMessage: String? = null,
    ) : AdminDisputeQueueUiState
}
