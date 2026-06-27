package com.neighbortoolshare.feature.discovery

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.favorites.domain.FavoritesRepository
import com.neighbortoolshare.core.navigation.ItemDetailRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ItemDetailContent(
    val item: ToolItemSummary,
    val isFavorite: Boolean,
)

sealed interface ItemDetailUiState {
    data object Loading : ItemDetailUiState
    data class Content(val content: ItemDetailContent) : ItemDetailUiState
    data class Error(val message: String) : ItemDetailUiState
}

@HiltViewModel
class ItemDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val catalogRepository: CatalogRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<ItemDetailRoute>()

    private val _uiState = MutableStateFlow<ItemDetailUiState>(ItemDetailUiState.Loading)
    val uiState: StateFlow<ItemDetailUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ItemDetailUiState.Loading
            when (val result = catalogRepository.getItem(route.itemId)) {
                is AppResult.Success -> {
                    val favorite = favoritesRepository.isFavorite(route.itemId)
                    _uiState.value = ItemDetailUiState.Content(
                        ItemDetailContent(item = result.value, isFavorite = favorite),
                    )
                }
                is AppResult.Failure -> _uiState.value = ItemDetailUiState.Error(result.error.message)
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            favoritesRepository.toggleFavorite(route.itemId)
            val current = _uiState.value
            if (current is ItemDetailUiState.Content) {
                _uiState.update {
                    ItemDetailUiState.Content(
                        current.content.copy(isFavorite = !current.content.isFavorite),
                    )
                }
            }
        }
    }
}
