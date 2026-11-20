package com.neighbortoolshare.feature.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.neighbortoolshare.R
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun InventoryRoute(
    onBack: () -> Unit,
    viewModel: InventoryViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        InventoryUiState.Loading -> LoadingContent(stringResource(R.string.inventory_loading))
        InventoryUiState.Empty -> Column(Modifier.fillMaxSize()) {
            EmptyContent(
                title = stringResource(R.string.inventory_empty_title),
                supporting = stringResource(R.string.inventory_empty_supporting),
            )
            PrimaryButton(
                text = stringResource(R.string.action_back),
                onClick = onBack,
                modifier = Modifier.padding(24.dp),
            )
        }
        is InventoryUiState.Error -> ErrorContent(
            message = state.message,
            onRetry = viewModel::refresh,
        )
        is InventoryUiState.Content -> InventoryScreen(
            items = state.items,
            dailyPrice = viewModel::dailyPrice,
            deposit = viewModel::deposit,
            onPause = viewModel::pauseItem,
            onArchive = viewModel::archiveItem,
            onPublish = viewModel::publishItem,
            onBack = onBack,
            onRetry = viewModel::refresh,
        )
    }
}

@Composable
fun InventoryScreen(
    items: List<ToolItemSummary>,
    dailyPrice: (ToolItemSummary) -> com.neighbortoolshare.core.money.Money,
    deposit: (ToolItemSummary) -> com.neighbortoolshare.core.money.Money,
    onPause: (String) -> Unit,
    onArchive: (String) -> Unit,
    onPublish: (String) -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.inventory_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.inventory_supporting))
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(items, key = { it.id }) { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(text = item.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = stringResource(
                            R.string.inventory_item_meta,
                            item.category,
                            item.neighborhoodLabel,
                            item.status,
                        ),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    MoneyText(money = dailyPrice(item))
                    Text(text = stringResource(R.string.inventory_deposit_label))
                    MoneyText(money = deposit(item))
                    PrimaryButton(
                        text = stringResource(R.string.inventory_pause),
                        onClick = { onPause(item.id) },
                    )
                    PrimaryButton(
                        text = stringResource(R.string.inventory_archive),
                        onClick = { onArchive(item.id) },
                    )
                    PrimaryButton(
                        text = stringResource(R.string.inventory_publish),
                        onClick = { onPublish(item.id) },
                    )
                }
                HorizontalDivider()
            }
        }
        PrimaryButton(text = stringResource(R.string.action_retry), onClick = onRetry)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
