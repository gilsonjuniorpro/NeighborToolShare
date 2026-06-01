package com.neighbortoolshare.feature.discovery

import com.neighbortoolshare.core.catalog.domain.ToolItemSummary

sealed interface ItemDetailUiState {
    data object Loading : ItemDetailUiState
    data class Content(val item: ToolItemSummary) : ItemDetailUiState
    data class Error(val message: String) : ItemDetailUiState
}
