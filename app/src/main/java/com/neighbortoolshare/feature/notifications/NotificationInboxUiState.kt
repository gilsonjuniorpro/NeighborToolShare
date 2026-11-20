package com.neighbortoolshare.feature.notifications

import com.neighbortoolshare.core.notifications.domain.AppNotification

sealed interface NotificationInboxUiState {
    data object Loading : NotificationInboxUiState
    data object SignedOut : NotificationInboxUiState
    data object Empty : NotificationInboxUiState
    data class Content(val items: List<AppNotification>) : NotificationInboxUiState
    data class Error(val message: String) : NotificationInboxUiState
}
