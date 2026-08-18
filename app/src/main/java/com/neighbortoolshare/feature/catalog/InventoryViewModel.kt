package com.neighbortoolshare.feature.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
import com.neighbortoolshare.core.catalog.domain.ItemStatus
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface InventoryUiState {
    data object Loading : InventoryUiState
    data object Empty : InventoryUiState
    data class Content(val items: List<ToolItemSummary>) : InventoryUiState
    data class Error(val message: String) : InventoryUiState
}

@HiltViewModel
class InventoryViewModel @Inject constructor(
    private val catalogRepository: CatalogRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<InventoryUiState>(InventoryUiState.Loading)
    val uiState: StateFlow<InventoryUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = InventoryUiState.Loading
            when (val result = catalogRepository.listItems()) {
                is AppResult.Success -> {
                    _uiState.value = if (result.value.isEmpty()) {
                        InventoryUiState.Empty
                    } else {
                        InventoryUiState.Content(result.value)
                    }
                }
                is AppResult.Failure -> {
                    _uiState.value = InventoryUiState.Error(result.error.message)
                }
            }
        }
    }

    fun dailyPrice(item: ToolItemSummary): Money =
        Money(amountMinor = item.dailyPriceMinor, currencyCode = item.currencyCode)

    fun pauseItem(itemId: String) = setStatus(itemId, ItemStatus.PAUSED)
    fun archiveItem(itemId: String) = setStatus(itemId, ItemStatus.ARCHIVED)
    fun publishItem(itemId: String) = setStatus(itemId, ItemStatus.PUBLISHED)

    private fun setStatus(itemId: String, status: ItemStatus) {
        viewModelScope.launch {
            catalogRepository.setItemStatus(itemId, status)
            refresh()
        }
    }

    fun deposit(item: ToolItemSummary): Money =
        Money(amountMinor = item.depositMinor, currencyCode = item.currencyCode)
}
