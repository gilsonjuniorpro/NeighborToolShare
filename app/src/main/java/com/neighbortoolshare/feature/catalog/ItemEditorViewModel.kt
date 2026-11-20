package com.neighbortoolshare.feature.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.ItemMediaRules
import com.neighbortoolshare.core.catalog.domain.ItemStatus
import com.neighbortoolshare.core.catalog.domain.PlatformFeeCalculator
import com.neighbortoolshare.core.catalog.domain.SuggestedDepositCalculator
import com.neighbortoolshare.core.catalog.domain.ToolItemDraft
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemEditorViewModel @Inject constructor(
    private val catalogRepository: CatalogRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(ItemEditorUiState())
    val uiState: StateFlow<ItemEditorUiState> = _uiState.asStateFlow()

    init {
        refreshPreviews()
    }

    fun onTitleChange(value: String) = updateField { copy(title = value, saved = false) }
    fun onDailyPriceChange(value: String) = updateField {
        copy(dailyPriceMinor = value.filter { it.isDigit() }, saved = false)
    }.also { refreshPreviews() }
    fun onCategoryChange(category: ItemCategory) = updateField {
        copy(category = category, saved = false)
    }.also { refreshPreviews() }
    fun onPhotoCountChange(count: Int) = updateField { copy(photoCount = count, saved = false) }

    fun onSaveDraft() {
        viewModelScope.launch {
            val state = _uiState.value
            if (state.title.isBlank()) {
                _uiState.update { it.copy(errorMessage = "Title is required") }
                return@launch
            }
            if (!ItemMediaRules.isComplete(List(state.photoCount) { index ->
                    com.neighbortoolshare.core.catalog.domain.ItemMedia(
                        id = "tmp-$index",
                        itemId = state.itemId,
                        uriOrAssetKey = "local://$index",
                        sortOrder = index,
                        isCover = index == 0,
                    )
                })
            ) {
                _uiState.update { it.copy(errorMessage = "Add at least two photos") }
                return@launch
            }
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            val draft = ToolItemDraft(
                id = state.itemId,
                title = state.title.trim(),
                category = state.category.storageKey,
                neighborhoodLabel = state.neighborhoodLabel,
                dailyPriceMinor = state.dailyPriceMinor.toLongOrNull() ?: 0L,
                depositMinor = state.suggestedDepositMinor,
                status = ItemStatus.DRAFT.name.lowercase(),
            )
            when (val result = if (state.itemId.isBlank()) {
                catalogRepository.createItem(draft)
            } else {
                catalogRepository.updateItem(draft)
            }) {
                is AppResult.Success -> _uiState.update {
                    it.copy(isSaving = false, saved = true, itemId = result.value.id)
                }
                is AppResult.Failure -> _uiState.update {
                    it.copy(isSaving = false, errorMessage = result.error.message)
                }
            }
        }
    }

    private fun updateField(block: ItemEditorUiState.() -> ItemEditorUiState): ItemEditorUiState {
        _uiState.update(block)
        return _uiState.value
    }

    private fun refreshPreviews() {
        val state = _uiState.value
        val daily = Money.usd(state.dailyPriceMinor.toLongOrNull() ?: 0L)
        val replacement = Money.usd(state.replacementValueMinor.toLongOrNull() ?: 0L)
        _uiState.update {
            it.copy(
                platformFeePreviewMinor = PlatformFeeCalculator.feeFor(daily).amountMinor,
                suggestedDepositMinor = SuggestedDepositCalculator.suggest(
                    replacementValue = replacement,
                    category = state.category,
                ).amountMinor,
            )
        }
    }
}
