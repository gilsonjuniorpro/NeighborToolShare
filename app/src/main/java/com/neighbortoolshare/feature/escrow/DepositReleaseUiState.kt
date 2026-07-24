package com.neighbortoolshare.feature.escrow

import com.neighbortoolshare.core.escrow.domain.DepositHold

sealed interface DepositReleaseUiState {
    data object Loading : DepositReleaseUiState
    data class Ready(
        val hold: DepositHold,
        val busy: Boolean = false,
        val errorMessage: String? = null,
    ) : DepositReleaseUiState
    data class Error(val message: String) : DepositReleaseUiState
}
