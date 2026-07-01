package com.neighbortoolshare.feature.discovery

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.search.domain.HomeSection
import com.neighbortoolshare.core.search.domain.HomeSectionType
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun DiscoveryHomeRoute(
    onBack: () -> Unit,
    onOpenItem: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenMapList: () -> Unit,
    viewModel: DiscoveryHomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        DiscoveryHomeUiState.Loading -> LoadingContent(stringResource(R.string.discovery_loading))
        DiscoveryHomeUiState.Empty -> Column(Modifier.fillMaxSize()) {
            EmptyContent(
                title = stringResource(R.string.discovery_empty_title),
                supporting = stringResource(R.string.discovery_empty_supporting),
            )
            PrimaryButton(
                text = stringResource(R.string.action_back),
                onClick = onBack,
                modifier = Modifier.padding(24.dp),
            )
        }
        is DiscoveryHomeUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is DiscoveryHomeUiState.Content -> DiscoveryHomeScreen(
            sections = state.sections,
            onOpenItem = onOpenItem,
            onOpenSearch = onOpenSearch,
            onOpenMapList = onOpenMapList,
            onBack = onBack,
            onRetry = viewModel::refresh,
        )
    }
}

@Composable
fun DiscoveryHomeScreen(
    sections: List<HomeSection>,
    onOpenItem: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenMapList: () -> Unit,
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
            text = stringResource(R.string.discovery_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        PrimaryButton(text = stringResource(R.string.search_open), onClick = onOpenSearch)
        PrimaryButton(text = stringResource(R.string.map_list_open), onClick = onOpenMapList)
        sections.forEach { section ->
            if (section.items.isEmpty()) return@forEach
            Text(
                text = sectionTitle(section.type),
                style = MaterialTheme.typography.titleMedium,
            )
            section.items.forEach { item ->
                DiscoveryItemRow(item = item, onClick = { onOpenItem(item.id) })
                HorizontalDivider()
            }
        }
        PrimaryButton(text = stringResource(R.string.action_retry), onClick = onRetry)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}

@Composable
private fun DiscoveryItemRow(item: ToolItemSummary, onClick: () -> Unit) {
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

@Composable
private fun sectionTitle(type: HomeSectionType): String = when (type) {
    HomeSectionType.NEAR_YOU -> stringResource(R.string.discovery_section_near_you)
    HomeSectionType.AVAILABLE_TODAY -> stringResource(R.string.discovery_section_available_today)
    HomeSectionType.LOW_DEPOSIT -> stringResource(R.string.discovery_section_low_deposit)
    HomeSectionType.POPULAR_IN_NEIGHBORHOOD -> stringResource(R.string.discovery_section_popular)
}
