package com.neighbortoolshare.core.catalog.data

import com.neighbortoolshare.core.catalog.data.dto.ToolItemDto
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
import com.neighbortoolshare.core.catalog.domain.ItemStatus
import com.neighbortoolshare.core.catalog.domain.ToolItemDraft
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CatalogRepositoryImpl @Inject constructor(
    private val dataSource: CatalogDataSource,
) : CatalogRepository {
    override fun observeItems(): Flow<List<ToolItemSummary>> = flow {
        when (val result = listItems()) {
            is AppResult.Success -> emit(result.value)
            is AppResult.Failure -> emit(emptyList())
        }
    }

    override suspend fun listItems(): AppResult<List<ToolItemSummary>> =
        dataSource.listItems().map { dtos -> dtos.map { it.toSummary() } }

    override suspend fun getItem(itemId: String): AppResult<ToolItemSummary> =
        dataSource.getItem(itemId).map { it.toSummary() }

    override suspend fun createItem(draft: ToolItemDraft): AppResult<ToolItemSummary> =
        dataSource.createItem(draft.toDto()).map { it.toSummary() }

    override suspend fun updateItem(draft: ToolItemDraft): AppResult<ToolItemSummary> =
        dataSource.updateItem(draft.toDto()).map { it.toSummary() }

    override suspend fun setItemStatus(itemId: String, status: ItemStatus): AppResult<ToolItemSummary> =
        dataSource.setItemStatus(itemId, status.name.lowercase()).map { it.toSummary() }
}

private fun ToolItemDto.toSummary(): ToolItemSummary =
    ToolItemSummary(
        id = id,
        title = title,
        category = category,
        neighborhoodLabel = neighborhoodLabel,
        dailyPriceMinor = dailyPriceMinor,
        depositMinor = depositMinor,
        currencyCode = currencyCode,
        status = status,
    )

private fun ToolItemDraft.toDto(): ToolItemDto =
    ToolItemDto(
        id = id,
        title = title,
        category = category,
        neighborhoodLabel = neighborhoodLabel,
        dailyPriceMinor = dailyPriceMinor,
        depositMinor = depositMinor,
        currencyCode = currencyCode,
        status = status,
    )
