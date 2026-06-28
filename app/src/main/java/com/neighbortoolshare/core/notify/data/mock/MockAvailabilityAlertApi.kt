package com.neighbortoolshare.core.notify.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.notify.domain.AvailabilityAlert
import com.neighbortoolshare.core.notify.domain.AvailabilityAlertRepository
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockAvailabilityAlertApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : AvailabilityAlertRepository {
    private val alerts = MutableStateFlow<List<AvailabilityAlert>>(emptyList())

    override fun observeAlerts(userId: String): Flow<List<AvailabilityAlert>> =
        alerts.map { list -> list.filter { it.userId == userId } }

    override suspend fun subscribe(itemId: String, userId: String): AppResult<AvailabilityAlert> {
        val existing = alerts.value.firstOrNull { it.itemId == itemId && it.userId == userId }
        if (existing != null) return AppResult.success(existing)
        val alert = AvailabilityAlert(
            id = idGenerator.next("alert"),
            itemId = itemId,
            userId = userId,
        )
        return simulator.run {
            alerts.value = alerts.value + alert
            alert
        }
    }

    override suspend fun unsubscribe(alertId: String): AppResult<Unit> {
        if (alerts.value.none { it.id == alertId }) {
            return AppResult.failure(AppError.NotFound(resourceId = alertId))
        }
        return simulator.run {
            alerts.value = alerts.value.filterNot { it.id == alertId }
        }
    }
}
