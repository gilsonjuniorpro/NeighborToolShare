package com.neighbortoolshare.feature.booking

import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary

sealed interface BookingRequestUiState {
    data object LoadingItem : BookingRequestUiState
    data class Ready(
        val item: ToolItemSummary,
        val message: String = "",
        val submitting: Boolean = false,
        val errorMessage: String? = null,
    ) : BookingRequestUiState
    data class Success(val booking: Booking) : BookingRequestUiState
    data class Error(val message: String) : BookingRequestUiState
}
