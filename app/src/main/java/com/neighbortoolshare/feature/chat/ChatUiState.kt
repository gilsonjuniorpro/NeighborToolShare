package com.neighbortoolshare.feature.chat

import com.neighbortoolshare.core.chat.domain.ChatMessage

sealed interface ChatUiState {
    data object Loading : ChatUiState
    data class Content(
        val messages: List<ChatMessage>,
        val draft: String = "",
        val sending: Boolean = false,
        val errorMessage: String? = null,
    ) : ChatUiState
    data class Error(val message: String) : ChatUiState
}
