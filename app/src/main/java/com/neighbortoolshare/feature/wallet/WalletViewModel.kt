package com.neighbortoolshare.feature.wallet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.wallet.domain.WalletRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WalletViewModel @Inject constructor(
    private val walletRepository: WalletRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<WalletUiState>(WalletUiState.Loading)
    val uiState: StateFlow<WalletUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = WalletUiState.Loading
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = WalletUiState.SignedOut
                return@launch
            }
            when (val result = walletRepository.getBalance(user.id)) {
                is AppResult.Success -> _uiState.value = WalletUiState.Content(result.value)
                is AppResult.Failure -> _uiState.value = WalletUiState.Error(result.error.message)
            }
        }
    }

    fun requestPayout() {
        val current = _uiState.value as? WalletUiState.Content ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(busy = true, errorMessage = null)
            when (
                val result = walletRepository.requestPayout(
                    current.balance.userId,
                    current.balance.available,
                )
            ) {
                is AppResult.Success -> _uiState.value = WalletUiState.Content(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(busy = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
