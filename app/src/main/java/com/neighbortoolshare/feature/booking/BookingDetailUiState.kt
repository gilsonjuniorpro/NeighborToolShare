package com.neighbortoolshare.feature.booking

import com.neighbortoolshare.core.booking.domain.Booking

sealed interface BookingDetailUiState {
    data object Loading : BookingDetailUiState
    data class Content(
        val booking: Booking,
        val actionError: String? = null,
        val busy: Boolean = false,
    ) : BookingDetailUiState
    data class Error(val message: String) : BookingDetailUiState
}
