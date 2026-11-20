package com.neighbortoolshare.feature.discovery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton
import com.neighbortoolshare.feature.catalog.AvailabilityCalendarShell

@Composable
fun ItemDetailRoute(
    onBack: () -> Unit,
    onRequestBooking: (String) -> Unit,
    viewModel: ItemDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        ItemDetailUiState.Loading -> LoadingContent(stringResource(R.string.item_detail_loading))
        is ItemDetailUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is ItemDetailUiState.Content -> ItemDetailScreen(
            item = state.content.item,
            isFavorite = state.content.isFavorite,
            onToggleFavorite = viewModel::toggleFavorite,
            onNotifyWhenAvailable = viewModel::notifyWhenAvailable,
            notifyMessage = state.content.notifyMessage,
            onBack = onBack,
            onRequestBooking = { onRequestBooking(state.content.item.id) },
        )
    }
}

@Composable
fun ItemDetailScreen(
    item: ToolItemSummary,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onNotifyWhenAvailable: () -> Unit,
    notifyMessage: String?,
    onBack: () -> Unit,
    onRequestBooking: () -> Unit,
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
            text = stringResource(R.string.item_detail_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = item.title, style = MaterialTheme.typography.titleLarge)
        Text(text = stringResource(R.string.item_detail_category, item.category))
        Text(text = stringResource(R.string.item_detail_neighborhood, item.neighborhoodLabel))
        Text(text = stringResource(R.string.item_detail_daily_price))
        MoneyText(money = Money(item.dailyPriceMinor, item.currencyCode))
        Text(text = stringResource(R.string.item_detail_deposit))
        MoneyText(money = Money(item.depositMinor, item.currencyCode))
        Text(text = stringResource(R.string.item_detail_status, item.status))
        AvailabilityCalendarShell(itemTitle = item.title, availableDaysLabel = "Fri–Sun")
        PrimaryButton(
            text = stringResource(
                if (isFavorite) R.string.item_detail_favorite_remove else R.string.item_detail_favorite_add,
            ),
            onClick = onToggleFavorite,
        )
        PrimaryButton(
            text = stringResource(R.string.item_detail_notify),
            onClick = onNotifyWhenAvailable,
        )
        if (notifyMessage == "saved") {
            Text(text = stringResource(R.string.item_detail_notify_saved))
        } else if (notifyMessage != null) {
            Text(text = notifyMessage, color = MaterialTheme.colorScheme.error)
        }
        PrimaryButton(
            text = stringResource(R.string.item_detail_request_booking),
            onClick = onRequestBooking,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
