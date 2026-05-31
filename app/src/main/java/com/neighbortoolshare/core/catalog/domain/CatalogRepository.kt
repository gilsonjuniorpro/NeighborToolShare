package com.neighbortoolshare.core.catalog.domain

import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {
    fun observeItems(): Flow<List<ToolItemSummary>>
    suspend fun listItems(): AppResult<List<ToolItemSummary>>
    suspend fun getItem(itemId: String): AppResult<ToolItemSummary>
    suspend fun createItem(draft: ToolItemDraft): AppResult<ToolItemSummary>
    suspend fun updateItem(draft: ToolItemDraft): AppResult<ToolItemSummary>
    suspend fun setItemStatus(itemId: String, status: ItemStatus): AppResult<ToolItemSummary>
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

data class ToolItemDraft(
    val id: String = "",
    val title: String,
    val category: String,
    val neighborhoodLabel: String,
    val dailyPriceMinor: Long,
    val depositMinor: Long,
    val currencyCode: String = "USD",
    val status: String = "draft",
)
