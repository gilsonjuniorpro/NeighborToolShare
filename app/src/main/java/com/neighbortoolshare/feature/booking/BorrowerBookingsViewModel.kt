package com.neighbortoolshare.feature.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.booking.domain.BookingRepository
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BorrowerBookingsViewModel @Inject constructor(
    private val bookingRepository: BookingRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<BorrowerBookingsUiState>(BorrowerBookingsUiState.Loading)
    val uiState: StateFlow<BorrowerBookingsUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = BorrowerBookingsUiState.Loading
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = BorrowerBookingsUiState.SignedOut
                return@launch
            }
            when (val result = bookingRepository.listBookingsForBorrower(user.id)) {
                is AppResult.Success -> {
                    _uiState.value = if (result.value.isEmpty()) {
                        BorrowerBookingsUiState.Empty
                    } else {
                        BorrowerBookingsUiState.Content(result.value)
                    }
                }
                is AppResult.Failure -> {
                    _uiState.value = BorrowerBookingsUiState.Error(result.error.message)
                }
            }
        }
    }
}
