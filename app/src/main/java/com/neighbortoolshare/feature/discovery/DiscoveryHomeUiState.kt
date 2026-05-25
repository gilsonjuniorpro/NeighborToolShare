package com.neighbortoolshare.feature.discovery

import com.neighbortoolshare.core.search.domain.HomeSection

sealed interface DiscoveryHomeUiState {
    data object Loading : DiscoveryHomeUiState
    data object Empty : DiscoveryHomeUiState
    data class Content(val sections: List<HomeSection>) : DiscoveryHomeUiState
    data class Error(val message: String) : DiscoveryHomeUiState
}
