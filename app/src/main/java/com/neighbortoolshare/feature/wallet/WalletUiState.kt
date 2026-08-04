package com.neighbortoolshare.feature.wallet

import com.neighbortoolshare.core.wallet.domain.WalletBalance

sealed interface WalletUiState {
    data object Loading : WalletUiState
    data object SignedOut : WalletUiState
    data class Content(
        val balance: WalletBalance,
        val busy: Boolean = false,
        val errorMessage: String? = null,
    ) : WalletUiState
    data class Error(val message: String) : WalletUiState
}
