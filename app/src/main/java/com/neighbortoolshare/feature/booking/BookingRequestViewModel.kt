package com.neighbortoolshare.feature.booking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.booking.domain.BookingRepository
import com.neighbortoolshare.core.booking.domain.CreateBookingRequest
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.navigation.BookingRequestRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.temporal.ChronoUnit
import javax.inject.Inject

@HiltViewModel
class BookingRequestViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val catalogRepository: CatalogRepository,
    private val bookingRepository: BookingRepository,
    private val authRepository: AuthRepository,
    private val idGenerator: IdGenerator,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<BookingRequestRoute>()

    private val _uiState = MutableStateFlow<BookingRequestUiState>(BookingRequestUiState.LoadingItem)
    val uiState: StateFlow<BookingRequestUiState> = _uiState.asStateFlow()

    init {
        loadItem()
    }

    fun onMessageChange(value: String) {
        val current = _uiState.value
        if (current is BookingRequestUiState.Ready) {
            _uiState.value = current.copy(message = value, errorMessage = null)
        }
    }

    fun submit() {
        val current = _uiState.value as? BookingRequestUiState.Ready ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(submitting = true, errorMessage = null)
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = current.copy(submitting = false, errorMessage = "Sign in required")
                return@launch
            }
            val start = Instant.now().plus(1, ChronoUnit.DAYS)
            val end = start.plus(2, ChronoUnit.DAYS)
            val result = bookingRepository.createBooking(
                CreateBookingRequest(
                    itemId = current.item.id,
                    borrowerUserId = user.id,
                    lenderUserId = "user-marcus",
                    startAt = start,
                    endAt = end,
                    dailyPriceMinor = current.item.dailyPriceMinor,
                    depositMinor = current.item.depositMinor,
                    currencyCode = current.item.currencyCode,
                    idempotencyKey = idGenerator.next("idem"),
                    messageToLender = current.message,
                ),
            )
            when (result) {
                is AppResult.Success -> _uiState.value = BookingRequestUiState.Success(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(
                        submitting = false,
                        errorMessage = result.error.message,
                    )
                }
            }
        }
    }

    private fun loadItem() {
        viewModelScope.launch {
            when (val result = catalogRepository.getItem(route.itemId)) {
                is AppResult.Success -> {
                    _uiState.value = BookingRequestUiState.Ready(item = result.value)
                }
                is AppResult.Failure -> {
                    _uiState.value = BookingRequestUiState.Error(result.error.message)
                }
            }
        }
    }
}
