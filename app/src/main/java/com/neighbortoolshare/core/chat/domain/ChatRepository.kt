package com.neighbortoolshare.core.chat.domain

import com.neighbortoolshare.core.result.AppResult

interface ChatRepository {
    suspend fun listMessages(bookingId: String): AppResult<List<ChatMessage>>
    suspend fun sendMessage(bookingId: String, senderUserId: String, body: String): AppResult<ChatMessage>
}
