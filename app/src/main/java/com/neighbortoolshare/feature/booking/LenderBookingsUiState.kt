package com.neighbortoolshare.feature.booking

import com.neighbortoolshare.core.booking.domain.Booking

sealed interface LenderBookingsUiState {
    data object Loading : LenderBookingsUiState
    data object SignedOut : LenderBookingsUiState
    data object Empty : LenderBookingsUiState
    data class Content(val bookings: List<Booking>) : LenderBookingsUiState
    data class Error(val message: String) : LenderBookingsUiState
}
