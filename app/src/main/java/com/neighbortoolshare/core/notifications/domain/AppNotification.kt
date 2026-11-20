package com.neighbortoolshare.core.notifications.domain

import java.time.Instant

enum class NotificationKind {
    BOOKING_UPDATE,
    DEPOSIT,
    DISPUTE,
    CHAT,
    SYSTEM,
}

data class AppNotification(
    val id: String,
    val userId: String,
    val kind: NotificationKind,
    val title: String,
    val body: String,
    val createdAt: Instant,
    val read: Boolean = false,
)
