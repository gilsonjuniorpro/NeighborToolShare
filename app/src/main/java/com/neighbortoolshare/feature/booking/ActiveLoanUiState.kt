package com.neighbortoolshare.feature.booking

import com.neighbortoolshare.core.booking.domain.ActiveLoanReminder
import com.neighbortoolshare.core.booking.domain.Booking

sealed interface ActiveLoanUiState {
    data object Loading : ActiveLoanUiState
    data class Error(val message: String) : ActiveLoanUiState
    data class Content(
        val booking: Booking,
        val reminder: ActiveLoanReminder,
        val busy: Boolean = false,
        val actionError: String? = null,
        val extendSuccess: Boolean = false,
    ) : ActiveLoanUiState
}
