package com.neighbortoolshare.feature.disputes

import com.neighbortoolshare.core.disputes.domain.Dispute

sealed interface OpenDisputeUiState {
    data class Form(
        val reason: String = "",
        val submitting: Boolean = false,
        val errorMessage: String? = null,
    ) : OpenDisputeUiState
    data class Success(val dispute: Dispute) : OpenDisputeUiState
}
