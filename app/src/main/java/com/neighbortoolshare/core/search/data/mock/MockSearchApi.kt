package com.neighbortoolshare.core.search.data.mock

import com.neighbortoolshare.core.catalog.data.mock.MockCatalogApi
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.search.domain.HomeSection
import com.neighbortoolshare.core.search.domain.HomeSectionBuilder
import com.neighbortoolshare.core.search.domain.SearchFilters
import com.neighbortoolshare.core.search.domain.SearchMatcher
import com.neighbortoolshare.core.search.domain.SearchRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockSearchApi @Inject constructor(
    private val catalogApi: MockCatalogApi,
    private val simulator: DemoNetworkSimulator,
) : SearchRepository {
    override suspend fun search(filters: SearchFilters): AppResult<List<ToolItemSummary>> {
        val listed = catalogApi.listItems()
        return when (listed) {
            is AppResult.Failure -> listed
            is AppResult.Success -> simulator.run {
                listed.value
                    .map { dto ->
                        ToolItemSummary(
                            id = dto.id,
                            title = dto.title,
                            category = dto.category,
                            neighborhoodLabel = dto.neighborhoodLabel,
                            dailyPriceMinor = dto.dailyPriceMinor,
                            depositMinor = dto.depositMinor,
                            currencyCode = dto.currencyCode,
                            status = dto.status,
                        )
                    }
                    .filter { SearchMatcher.matches(it, filters) }
            }
        }
    }

    override suspend fun homeSections(): AppResult<List<HomeSection>> {
        val listed = catalogApi.listItems()
        return when (listed) {
            is AppResult.Failure -> listed
            is AppResult.Success -> simulator.run {
                val summaries = listed.value.map { dto ->
                    ToolItemSummary(
                        id = dto.id,
                        title = dto.title,
                        category = dto.category,
                        neighborhoodLabel = dto.neighborhoodLabel,
                        dailyPriceMinor = dto.dailyPriceMinor,
                        depositMinor = dto.depositMinor,
                        currencyCode = dto.currencyCode,
                        status = dto.status,
                    )
                }
                HomeSectionBuilder.build(summaries)
            }
        }
    }
}
