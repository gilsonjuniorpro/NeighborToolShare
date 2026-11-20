package com.neighbortoolshare.core.chat.domain

import java.time.Instant

data class ChatMessage(
    val id: String,
    val bookingId: String,
    val senderUserId: String,
    val body: String,
    val sentAt: Instant,
)
