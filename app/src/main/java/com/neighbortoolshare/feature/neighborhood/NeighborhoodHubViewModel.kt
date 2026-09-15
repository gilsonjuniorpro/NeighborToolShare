package com.neighbortoolshare.feature.neighborhood

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.neighborhood.domain.NeighborhoodRepository
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class NeighborhoodHubViewModel @Inject constructor(
    private val neighborhoodRepository: NeighborhoodRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<NeighborhoodHubUiState>(NeighborhoodHubUiState.Loading)
    val uiState: StateFlow<NeighborhoodHubUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = NeighborhoodHubUiState.Loading
            when (val result = neighborhoodRepository.listGroups()) {
                is AppResult.Failure -> _uiState.value = NeighborhoodHubUiState.Error(result.error.message)
                is AppResult.Success -> {
                    _uiState.value = if (result.value.isEmpty()) {
                        NeighborhoodHubUiState.Empty
                    } else {
                        NeighborhoodHubUiState.Content(result.value)
                    }
                }
            }
        }
    }
}
