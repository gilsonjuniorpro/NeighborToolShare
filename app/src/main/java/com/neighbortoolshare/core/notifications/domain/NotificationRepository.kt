package com.neighbortoolshare.core.notifications.domain

import com.neighbortoolshare.core.result.AppResult

interface NotificationRepository {
    suspend fun listForUser(userId: String): AppResult<List<AppNotification>>
    suspend fun markRead(notificationId: String): AppResult<AppNotification>
}
