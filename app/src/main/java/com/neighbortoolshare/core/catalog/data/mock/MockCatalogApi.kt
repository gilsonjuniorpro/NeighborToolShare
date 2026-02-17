package com.neighbortoolshare.core.catalog.data.mock

import com.neighbortoolshare.core.catalog.data.CatalogDataSource
import com.neighbortoolshare.core.catalog.data.dto.ToolItemDto
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.result.AppResult
import javax.inject.Inject
import javax.inject.Singleton

/**
 * In-app catalog API. Seed data is filled in a follow-up slice.
 */
@Singleton
class MockCatalogApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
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
}
