package com.neighbortoolshare.feature.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.neighbortoolshare.R
import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.money.MoneyFormatter
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton
import java.util.Locale

@Composable
fun ItemEditorRoute(
    onBack: () -> Unit,
    viewModel: ItemEditorViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    if (uiState.isSaving) {
        LoadingContent(stringResource(R.string.item_editor_title))
        return
    }
    ItemEditorScreen(
        uiState = uiState,
        onTitleChange = viewModel::onTitleChange,
        onDailyPriceChange = viewModel::onDailyPriceChange,
        onCategoryChange = viewModel::onCategoryChange,
        onPhotoCountChange = viewModel::onPhotoCountChange,
        onSave = viewModel::onSaveDraft,
        onBack = onBack,
    )
}

@Composable
fun ItemEditorScreen(
    uiState: ItemEditorUiState,
    onTitleChange: (String) -> Unit,
    onDailyPriceChange: (String) -> Unit,
    onCategoryChange: (ItemCategory) -> Unit,
    onPhotoCountChange: (Int) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.item_editor_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        OutlinedTextField(
            value = uiState.title,
            onValueChange = onTitleChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.item_editor_name_label)) },
            singleLine = true,
        )
        OutlinedTextField(
            value = uiState.dailyPriceMinor,
            onValueChange = onDailyPriceChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.item_editor_price_label)) },
            singleLine = true,
        )
        Text(text = stringResource(R.string.item_editor_photos_label))
        Slider(
            value = uiState.photoCount.toFloat(),
            onValueChange = { onPhotoCountChange(it.toInt()) },
            valueRange = 0f..6f,
            steps = 5,
        )
        ItemCategory.entries.forEach { category ->
            FilterChip(
                selected = uiState.category == category,
                onClick = { onCategoryChange(category) },
                label = { Text(stringResource(category.labelRes())) },
            )
        }
        Text(
            text = stringResource(
                R.string.item_editor_fee_preview,
                MoneyFormatter.format(Money.usd(uiState.platformFeePreviewMinor), Locale.US),
            ),
        )
        Text(
            text = stringResource(
                R.string.item_editor_deposit_preview,
                MoneyFormatter.format(Money.usd(uiState.suggestedDepositMinor), Locale.US),
            ),
        )
        uiState.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        if (uiState.saved) {
            Text(stringResource(R.string.item_editor_saved), color = MaterialTheme.colorScheme.secondary)
        }
        PrimaryButton(text = stringResource(R.string.item_editor_save_draft), onClick = onSave)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
