package com.neighbortoolshare.feature.discovery

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.feature.catalog.labelRes
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun SearchRoute(
    onBack: () -> Unit,
    onOpenItem: (String) -> Unit,
    viewModel: SearchViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val category by viewModel.category.collectAsStateWithLifecycle()
    SearchScreen(
        query = query,
        category = category,
        uiState = uiState,
        onQueryChange = viewModel::onQueryChange,
        onCategoryChange = viewModel::onCategoryChange,
        onSearch = viewModel::search,
        onOpenItem = onOpenItem,
        onBack = onBack,
        onRetry = viewModel::search,
    )
}

@Composable
fun SearchScreen(
    query: String,
    category: ItemCategory? = null,
    uiState: SearchUiState,
    onQueryChange: (String) -> Unit,
    onCategoryChange: (ItemCategory?) -> Unit = {},
    onSearch: () -> Unit,
    onOpenItem: (String) -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.search_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.search_query_label)) },
            singleLine = true,
        )
        Text(text = stringResource(R.string.search_category_label))
        FilterChip(
            selected = category == null,
            onClick = { onCategoryChange(null) },
            label = { Text(stringResource(R.string.search_category_any)) },
        )
        ItemCategory.entries.forEach { option ->
            FilterChip(
                selected = category == option,
                onClick = { onCategoryChange(option) },
                label = { Text(stringResource(option.labelRes())) },
            )
        }
        PrimaryButton(text = stringResource(R.string.search_action), onClick = onSearch)
        when (uiState) {
            SearchUiState.Idle -> Text(
                text = stringResource(R.string.search_idle_supporting),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            SearchUiState.Loading -> LoadingContent(stringResource(R.string.search_loading))
            SearchUiState.Empty -> EmptyContent(
                title = stringResource(R.string.search_empty_title),
                supporting = stringResource(R.string.search_empty_supporting),
            )
            is SearchUiState.Error -> ErrorContent(message = uiState.message, onRetry = onRetry)
            is SearchUiState.Content -> {
                uiState.items.forEach { item ->
                    SearchResultRow(item = item, onClick = { onOpenItem(item.id) })
                    HorizontalDivider()
                }
            }
        }
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}

@Composable
private fun SearchResultRow(item: ToolItemSummary, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(text = item.title, style = MaterialTheme.typography.titleMedium)
        Text(
            text = stringResource(R.string.discovery_item_meta, item.category, item.neighborhoodLabel),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        MoneyText(money = Money(item.dailyPriceMinor, item.currencyCode))
    }
}
