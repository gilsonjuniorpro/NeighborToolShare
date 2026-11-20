package com.neighbortoolshare.feature.chat

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.chat.domain.ChatRepository
import com.neighbortoolshare.core.navigation.ChatRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val chatRepository: ChatRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<ChatRoute>()
    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState.Loading)
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ChatUiState.Loading
            when (val result = chatRepository.listMessages(route.bookingId)) {
                is AppResult.Success -> _uiState.value = ChatUiState.Content(result.value)
                is AppResult.Failure -> _uiState.value = ChatUiState.Error(result.error.message)
            }
        }
    }

    fun onDraftChange(value: String) {
        val current = _uiState.value as? ChatUiState.Content ?: return
        _uiState.value = current.copy(draft = value)
    }

    fun send() {
        val current = _uiState.value as? ChatUiState.Content ?: return
        if (current.draft.isBlank()) return
        viewModelScope.launch {
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = current.copy(errorMessage = "Sign in required")
                return@launch
            }
            _uiState.value = current.copy(sending = true, errorMessage = null)
            when (
                val result = chatRepository.sendMessage(route.bookingId, user.id, current.draft)
            ) {
                is AppResult.Success -> refresh()
                is AppResult.Failure -> {
                    _uiState.value = current.copy(sending = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
