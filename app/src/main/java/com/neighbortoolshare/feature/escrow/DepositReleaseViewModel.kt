package com.neighbortoolshare.feature.escrow

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.escrow.domain.DepositRepository
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.navigation.DepositReleaseRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DepositReleaseViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val depositRepository: DepositRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<DepositReleaseRoute>()
    private val _uiState = MutableStateFlow<DepositReleaseUiState>(DepositReleaseUiState.Loading)
    val uiState: StateFlow<DepositReleaseUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = DepositReleaseUiState.Loading
            when (val result = depositRepository.getHold(route.bookingId)) {
                is AppResult.Success -> _uiState.value = DepositReleaseUiState.Ready(result.value)
                is AppResult.Failure -> _uiState.value = DepositReleaseUiState.Error(result.error.message)
            }
        }
    }

    fun release() {
        val current = _uiState.value as? DepositReleaseUiState.Ready ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(busy = true, errorMessage = null)
            when (val result = depositRepository.release(route.bookingId)) {
                is AppResult.Success -> _uiState.value = DepositReleaseUiState.Ready(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(busy = false, errorMessage = result.error.message)
                }
            }
        }
    }

    fun retainHalf() {
        val current = _uiState.value as? DepositReleaseUiState.Ready ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(busy = true, errorMessage = null)
            val half = Money(
                amountMinor = current.hold.amount.amountMinor / 2,
                currencyCode = current.hold.amount.currencyCode,
            )
            when (val result = depositRepository.capture(route.bookingId, half)) {
                is AppResult.Success -> _uiState.value = DepositReleaseUiState.Ready(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(busy = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
