package com.neighbortoolshare.core.search.domain

import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.result.AppResult

interface SearchRepository {
    suspend fun search(filters: SearchFilters): AppResult<List<ToolItemSummary>>
    suspend fun homeSections(): AppResult<List<HomeSection>>
}
