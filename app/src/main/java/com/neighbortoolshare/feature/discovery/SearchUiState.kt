package com.neighbortoolshare.feature.discovery

import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.search.domain.SearchFilters

sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object Loading : SearchUiState
    data object Empty : SearchUiState
    data class Content(val items: List<ToolItemSummary>, val filters: SearchFilters) : SearchUiState
    data class Error(val message: String) : SearchUiState
}
