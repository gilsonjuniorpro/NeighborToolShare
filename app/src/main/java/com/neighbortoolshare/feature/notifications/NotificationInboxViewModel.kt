package com.neighbortoolshare.feature.notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.notifications.domain.NotificationRepository
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotificationInboxViewModel @Inject constructor(
    private val notificationRepository: NotificationRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<NotificationInboxUiState>(NotificationInboxUiState.Loading)
    val uiState: StateFlow<NotificationInboxUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = NotificationInboxUiState.Loading
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = NotificationInboxUiState.SignedOut
                return@launch
            }
            when (val result = notificationRepository.listForUser(user.id)) {
                is AppResult.Success -> {
                    _uiState.value = if (result.value.isEmpty()) {
                        NotificationInboxUiState.Empty
                    } else {
                        NotificationInboxUiState.Content(result.value)
                    }
                }
                is AppResult.Failure -> {
                    _uiState.value = NotificationInboxUiState.Error(result.error.message)
                }
            }
        }
    }

    fun markRead(id: String) {
        viewModelScope.launch {
            notificationRepository.markRead(id)
            refresh()
        }
    }
}
