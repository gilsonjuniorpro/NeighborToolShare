package com.neighbortoolshare.feature.booking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.booking.domain.BookingLifecycle
import com.neighbortoolshare.core.booking.domain.BookingRepository
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.navigation.BookingDetailRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookingDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val bookingRepository: BookingRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<BookingDetailRoute>()
    private val _uiState = MutableStateFlow<BookingDetailUiState>(BookingDetailUiState.Loading)
    val uiState: StateFlow<BookingDetailUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = BookingDetailUiState.Loading
            when (val result = bookingRepository.getBooking(route.bookingId)) {
                is AppResult.Success -> _uiState.value = BookingDetailUiState.Content(result.value)
                is AppResult.Failure -> _uiState.value = BookingDetailUiState.Error(result.error.message)
            }
        }
    }

    fun markReadyForPickup() = transition(BookingLifecycle::markReadyForPickup)
    fun startActive() = transition(BookingLifecycle::startActive)
    fun markReturnPending() = transition(BookingLifecycle::markReturnPending)
    fun complete() = transition(BookingLifecycle::complete)

    private fun transition(mapper: (BookingStatus) -> BookingStatus?) {
        val current = _uiState.value as? BookingDetailUiState.Content ?: return
        val next = mapper(current.booking.status) ?: run {
            _uiState.value = current.copy(actionError = "Invalid status transition")
            return
        }
        viewModelScope.launch {
            _uiState.value = current.copy(busy = true, actionError = null)
            when (val result = bookingRepository.transition(current.booking.id, next)) {
                is AppResult.Success -> _uiState.value = BookingDetailUiState.Content(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(busy = false, actionError = result.error.message)
                }
            }
        }
    }
}
