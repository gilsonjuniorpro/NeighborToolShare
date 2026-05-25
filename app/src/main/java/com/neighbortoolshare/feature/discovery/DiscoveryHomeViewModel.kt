package com.neighbortoolshare.feature.discovery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.search.domain.SearchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiscoveryHomeViewModel @Inject constructor(
    private val searchRepository: SearchRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DiscoveryHomeUiState>(DiscoveryHomeUiState.Loading)
    val uiState: StateFlow<DiscoveryHomeUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = DiscoveryHomeUiState.Loading
            when (val result = searchRepository.homeSections()) {
                is AppResult.Success -> {
                    _uiState.value = if (result.value.all { it.items.isEmpty() }) {
                        DiscoveryHomeUiState.Empty
                    } else {
                        DiscoveryHomeUiState.Content(result.value)
                    }
                }
                is AppResult.Failure -> {
                    _uiState.value = DiscoveryHomeUiState.Error(result.error.message)
                }
            }
        }
    }
}
