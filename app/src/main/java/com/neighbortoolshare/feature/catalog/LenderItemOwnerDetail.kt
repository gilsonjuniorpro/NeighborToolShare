package com.neighbortoolshare.feature.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.neighbortoolshare.R
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun LenderItemOwnerDetail(
    item: ToolItemSummary,
    onPause: () -> Unit,
    onArchive: () -> Unit,
    onPublish: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = stringResource(R.string.lender_owner_detail_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.lender_owner_detail_status, item.status))
        PrimaryButton(text = stringResource(R.string.inventory_pause), onClick = onPause)
        PrimaryButton(text = stringResource(R.string.inventory_archive), onClick = onArchive)
        PrimaryButton(text = stringResource(R.string.inventory_publish), onClick = onPublish)
    }
}
