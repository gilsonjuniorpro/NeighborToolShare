package com.neighbortoolshare.core.search.domain

import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.ItemCondition

data class SearchFilters(
    val query: String = "",
    val category: ItemCategory? = null,
    val maxDailyPriceMinor: Long? = null,
    val maxDepositMinor: Long? = null,
    val maxDistanceKm: Double? = null,
    val minCondition: ItemCondition? = null,
    val availableTodayOnly: Boolean = false,
)
