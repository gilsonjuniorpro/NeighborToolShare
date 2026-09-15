package com.neighbortoolshare.feature.neighborhood

import com.neighbortoolshare.core.neighborhood.domain.NeighborhoodGroup

sealed interface NeighborhoodHubUiState {
    data object Loading : NeighborhoodHubUiState
    data object Empty : NeighborhoodHubUiState
    data class Error(val message: String) : NeighborhoodHubUiState
    data class Content(val groups: List<NeighborhoodGroup>) : NeighborhoodHubUiState
}
