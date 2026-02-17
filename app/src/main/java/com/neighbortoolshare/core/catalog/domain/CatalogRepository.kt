package com.neighbortoolshare.core.catalog.domain

import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {
    fun observeItems(): Flow<List<ToolItemSummary>>
    suspend fun listItems(): AppResult<List<ToolItemSummary>>
}

data class ToolItemSummary(
    val id: String,
    val title: String,
    val category: String,
    val neighborhoodLabel: String,
    val dailyPriceMinor: Long,
    val depositMinor: Long,
    val currencyCode: String,
    val status: String,
)
