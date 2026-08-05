package com.neighbortoolshare.core.chat.data.mock

import com.neighbortoolshare.core.chat.domain.ChatMessage
import com.neighbortoolshare.core.chat.domain.ChatRepository
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.result.AppResult
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockChatApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : ChatRepository {
    @Volatile
    private var messages: List<ChatMessage> = emptyList()

    override suspend fun listMessages(bookingId: String): AppResult<List<ChatMessage>> =
        simulator.run { messages.filter { it.bookingId == bookingId } }

    override suspend fun sendMessage(
        bookingId: String,
        senderUserId: String,
        body: String,
    ): AppResult<ChatMessage> {
        val message = ChatMessage(
            id = idGenerator.next("msg"),
            bookingId = bookingId,
            senderUserId = senderUserId,
            body = body.trim(),
            sentAt = Instant.parse("2026-08-04T15:00:00Z"),
        )
        return simulator.run {
            messages = messages + message
            message
        }
    }
}
