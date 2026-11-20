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

@Composable
fun AvailabilityCalendarShell(
    itemTitle: String,
    availableDaysLabel: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = stringResource(R.string.availability_calendar_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.availability_calendar_item, itemTitle))
        Text(
            text = stringResource(R.string.availability_calendar_days, availableDaysLabel),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
