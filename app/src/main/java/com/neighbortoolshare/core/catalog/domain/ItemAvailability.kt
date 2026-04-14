package com.neighbortoolshare.core.catalog.domain

import java.time.Instant
import java.time.LocalTime

data class ItemAvailability(
    val itemId: String,
    val availableFrom: Instant,
    val availableTo: Instant,
    val bufferMinutes: Int = 30,
    val pickupWindows: List<PickupWindow> = emptyList(),
)

data class PickupWindow(
    val dayOfWeek: Int,
    val start: LocalTime,
    val end: LocalTime,
)
