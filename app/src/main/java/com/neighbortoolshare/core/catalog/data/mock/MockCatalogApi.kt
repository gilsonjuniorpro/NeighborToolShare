package com.neighbortoolshare.core.catalog.data.mock

import com.neighbortoolshare.core.catalog.data.CatalogDataSource
import com.neighbortoolshare.core.catalog.data.dto.ToolItemDto
import com.neighbortoolshare.core.catalog.domain.ProhibitedCategories
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockCatalogApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : CatalogDataSource {
    @Volatile
    private var items: List<ToolItemDto> = emptyList()

    fun replaceAll(next: List<ToolItemDto>) {
        items = next
    }

    fun clear() {
        items = emptyList()
    }

    override suspend fun listItems(): AppResult<List<ToolItemDto>> =
        simulator.run { items }

    override suspend fun getItem(itemId: String): AppResult<ToolItemDto> {
        val found = items.firstOrNull { it.id == itemId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = itemId))
        return simulator.run { found }
    }

    override suspend fun createItem(item: ToolItemDto): AppResult<ToolItemDto> {
        if (ProhibitedCategories.isProhibited(item.category)) {
            return AppResult.failure(AppError.Domain.ProhibitedCategory)
        }
        return simulator.run {
            val stored = item.copy(
                id = item.id.ifBlank { idGenerator.next("tool") },
                status = item.status.ifBlank { "draft" },
            )
            items = items + stored
            stored
        }
    }

    override suspend fun updateItem(item: ToolItemDto): AppResult<ToolItemDto> {
        if (items.none { it.id == item.id }) {
            return AppResult.failure(AppError.NotFound(resourceId = item.id))
        }
        if (ProhibitedCategories.isProhibited(item.category)) {
            return AppResult.failure(AppError.Domain.ProhibitedCategory)
        }
        return simulator.run {
            items = items.map { if (it.id == item.id) item else it }
            item
        }
    }

    override suspend fun setItemStatus(itemId: String, status: String): AppResult<ToolItemDto> {
        val existing = items.firstOrNull { it.id == itemId }
            ?: return AppResult.failure(AppError.NotFound(resourceId = itemId))
        return simulator.run {
            val updated = existing.copy(status = status)
            items = items.map { if (it.id == itemId) updated else it }
            updated
        }
    }
}
