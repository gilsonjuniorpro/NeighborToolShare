package com.neighbortoolshare.feature.booking

import com.neighbortoolshare.core.booking.domain.Booking

sealed interface BorrowerBookingsUiState {
    data object Loading : BorrowerBookingsUiState
    data object SignedOut : BorrowerBookingsUiState
    data object Empty : BorrowerBookingsUiState
    data class Content(val bookings: List<Booking>) : BorrowerBookingsUiState
    data class Error(val message: String) : BorrowerBookingsUiState
}
