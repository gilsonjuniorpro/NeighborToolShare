package com.neighbortoolshare.core.notify.domain

import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow

data class AvailabilityAlert(
    val id: String,
    val itemId: String,
    val userId: String,
)

interface AvailabilityAlertRepository {
    fun observeAlerts(userId: String): Flow<List<AvailabilityAlert>>
    suspend fun subscribe(itemId: String, userId: String): AppResult<AvailabilityAlert>
    suspend fun unsubscribe(alertId: String): AppResult<Unit>
}
