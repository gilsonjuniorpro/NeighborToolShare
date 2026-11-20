package com.neighbortoolshare.feature.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.booking.domain.BookingRepository
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.escrow.domain.AuthorizeDepositRequest
import com.neighbortoolshare.core.escrow.domain.DepositRepository
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LenderBookingsViewModel @Inject constructor(
    private val bookingRepository: BookingRepository,
    private val depositRepository: DepositRepository,
    private val authRepository: AuthRepository,
    private val idGenerator: IdGenerator,
) : ViewModel() {
    private val _uiState = MutableStateFlow<LenderBookingsUiState>(LenderBookingsUiState.Loading)
    val uiState: StateFlow<LenderBookingsUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = LenderBookingsUiState.Loading
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = LenderBookingsUiState.SignedOut
                return@launch
            }
            when (val result = bookingRepository.listBookingsForLender(user.id)) {
                is AppResult.Success -> {
                    _uiState.value = if (result.value.isEmpty()) {
                        LenderBookingsUiState.Empty
                    } else {
                        LenderBookingsUiState.Content(result.value)
                    }
                }
                is AppResult.Failure -> {
                    _uiState.value = LenderBookingsUiState.Error(result.error.message)
                }
            }
        }
    }

    fun confirm(bookingId: String) {
        viewModelScope.launch {
            when (val result = bookingRepository.transition(bookingId, BookingStatus.CONFIRMED)) {
                is AppResult.Success -> {
                    val booking = result.value
                    val deposit = depositRepository.authorize(
                        AuthorizeDepositRequest(
                            bookingId = booking.id,
                            amount = booking.depositAmount,
                            idempotencyKey = idGenerator.next("dep"),
                        ),
                    )
                    if (deposit is AppResult.Failure) {
                        _uiState.value = LenderBookingsUiState.Error(deposit.error.message)
                        return@launch
                    }
                    refresh()
                }
                is AppResult.Failure -> {
                    _uiState.value = LenderBookingsUiState.Error(result.error.message)
                }
            }
        }
    }
}
