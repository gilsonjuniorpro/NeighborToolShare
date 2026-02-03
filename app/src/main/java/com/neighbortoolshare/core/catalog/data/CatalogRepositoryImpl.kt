package com.neighbortoolshare.core.catalog.data

import com.neighbortoolshare.core.catalog.data.dto.ToolItemDto
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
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
