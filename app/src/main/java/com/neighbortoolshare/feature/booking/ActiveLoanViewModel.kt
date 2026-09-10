package com.neighbortoolshare.feature.booking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.booking.domain.ActiveLoanReminderFactory
import com.neighbortoolshare.core.booking.domain.BookingRepository
import com.neighbortoolshare.core.booking.domain.ExtendBookingRequest
import com.neighbortoolshare.core.navigation.ActiveLoanRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.Instant
import java.time.temporal.ChronoUnit
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@HiltViewModel
class ActiveLoanViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val bookingRepository: BookingRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<ActiveLoanRoute>()
    private val _uiState = MutableStateFlow<ActiveLoanUiState>(ActiveLoanUiState.Loading)
    val uiState: StateFlow<ActiveLoanUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ActiveLoanUiState.Loading
            when (val result = bookingRepository.getBooking(route.bookingId)) {
                is AppResult.Failure -> _uiState.value = ActiveLoanUiState.Error(result.error.message)
                is AppResult.Success -> {
                    val reminder = ActiveLoanReminderFactory.from(result.value)
                        ?: run {
                            _uiState.value = ActiveLoanUiState.Error("Booking is not an active loan")
                            return@launch
                        }
                    _uiState.value = ActiveLoanUiState.Content(result.value, reminder)
                }
            }
        }
    }

    fun requestOneDayExtension() {
        val current = _uiState.value as? ActiveLoanUiState.Content ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(busy = true, actionError = null, extendSuccess = false)
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = current.copy(busy = false, actionError = "Sign in required")
                return@launch
            }
            val newEnd = current.booking.endAt.plus(1, ChronoUnit.DAYS)
            when (
                val result = bookingRepository.extendBooking(
                    ExtendBookingRequest(current.booking.id, newEnd, user.id),
                )
            ) {
                is AppResult.Failure ->
                    _uiState.value = current.copy(busy = false, actionError = result.error.message)
                is AppResult.Success -> {
                    val reminder = ActiveLoanReminderFactory.from(result.value, Instant.now())
                        ?: ActiveLoanReminderFactory.from(result.value.copy(status = current.booking.status))!!
                    _uiState.value = ActiveLoanUiState.Content(
                        booking = result.value,
                        reminder = reminder,
                        extendSuccess = true,
                    )
                }
            }
        }
    }
}
