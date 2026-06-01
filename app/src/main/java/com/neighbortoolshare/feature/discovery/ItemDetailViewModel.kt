package com.neighbortoolshare.feature.discovery

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
import com.neighbortoolshare.core.navigation.ItemDetailRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val catalogRepository: CatalogRepository,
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
                is AppResult.Success -> _uiState.value = ItemDetailUiState.Content(result.value)
                is AppResult.Failure -> _uiState.value = ItemDetailUiState.Error(result.error.message)
            }
        }
    }
}
