package com.neighbortoolshare.core.catalog.data

import com.neighbortoolshare.core.catalog.data.dto.ToolItemDto
import com.neighbortoolshare.core.result.AppResult

interface CatalogDataSource {
    suspend fun listItems(): AppResult<List<ToolItemDto>>
    suspend fun getItem(itemId: String): AppResult<ToolItemDto>
    suspend fun createItem(item: ToolItemDto): AppResult<ToolItemDto>
    suspend fun updateItem(item: ToolItemDto): AppResult<ToolItemDto>
    suspend fun setItemStatus(itemId: String, status: String): AppResult<ToolItemDto>
}
