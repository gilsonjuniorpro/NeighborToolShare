package com.neighbortoolshare.feature.discovery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.search.domain.SearchFilters
import com.neighbortoolshare.core.search.domain.SearchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchRepository: SearchRepository,
) : ViewModel() {
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _category = MutableStateFlow<ItemCategory?>(null)
    val category: StateFlow<ItemCategory?> = _category.asStateFlow()

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    fun onQueryChange(value: String) {
        _query.value = value
    }

    fun onCategoryChange(value: ItemCategory?) {
        _category.value = value
    }

    fun search() {
        viewModelScope.launch {
            val filters = SearchFilters(
                query = _query.value.trim(),
                category = _category.value,
            )
            _uiState.value = SearchUiState.Loading
            when (val result = searchRepository.search(filters)) {
                is AppResult.Success -> {
                    _uiState.value = if (result.value.isEmpty()) {
                        SearchUiState.Empty
                    } else {
                        SearchUiState.Content(result.value, filters)
                    }
                }
                is AppResult.Failure -> {
                    _uiState.value = SearchUiState.Error(result.error.message)
                }
            }
        }
    }
}
