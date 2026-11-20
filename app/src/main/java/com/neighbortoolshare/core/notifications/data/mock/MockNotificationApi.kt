package com.neighbortoolshare.core.notifications.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.notifications.domain.AppNotification
import com.neighbortoolshare.core.notifications.domain.NotificationKind
import com.neighbortoolshare.core.notifications.domain.NotificationRepository
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockNotificationApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
) : NotificationRepository {
    @Volatile
    private var items: List<AppNotification> = listOf(
        AppNotification(
            id = "notif-1",
            userId = "user-ava",
            kind = NotificationKind.BOOKING_UPDATE,
            title = "Booking confirmed",
            body = "Marcus confirmed your drill booking.",
            createdAt = Instant.parse("2026-08-26T12:00:00Z"),
        ),
        AppNotification(
            id = "notif-2",
            userId = "user-marcus",
            kind = NotificationKind.DEPOSIT,
            title = "Deposit authorized",
            body = "A deposit hold is ready for your incoming booking.",
            createdAt = Instant.parse("2026-08-26T12:05:00Z"),
        ),
    )

    override suspend fun listForUser(userId: String): AppResult<List<AppNotification>> =
        simulator.run { items.filter { it.userId == userId } }

    override suspend fun markRead(notificationId: String): AppResult<AppNotification> {
        val found = items.firstOrNull { it.id == notificationId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = notificationId))
        return simulator.run {
            val updated = found.copy(read = true)
            items = items.map { if (it.id == notificationId) updated else it }
            updated
        }
    }
}
