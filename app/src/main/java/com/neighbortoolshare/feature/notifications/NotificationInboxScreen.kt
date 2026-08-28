package com.neighbortoolshare.feature.notifications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import com.neighbortoolshare.core.notifications.domain.AppNotification
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun NotificationInboxRoute(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    viewModel: NotificationInboxViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        NotificationInboxUiState.Loading -> LoadingContent(stringResource(R.string.notifications_loading))
        NotificationInboxUiState.SignedOut -> Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = stringResource(R.string.notifications_signed_out))
            PrimaryButton(text = stringResource(R.string.auth_sign_in_cta), onClick = onSignIn)
            PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
        }
        NotificationInboxUiState.Empty -> Column(Modifier.fillMaxSize()) {
            EmptyContent(
                title = stringResource(R.string.notifications_empty_title),
                supporting = stringResource(R.string.notifications_empty_supporting),
            )
            PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack, modifier = Modifier.padding(24.dp))
        }
        is NotificationInboxUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is NotificationInboxUiState.Content -> NotificationInboxScreen(
            items = state.items,
            onMarkRead = viewModel::markRead,
            onBack = onBack,
        )
    }
}

@Composable
fun NotificationInboxScreen(
    items: List<AppNotification>,
    onMarkRead: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.notifications_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        items.forEach { item ->
            Text(text = item.title, style = MaterialTheme.typography.titleMedium)
            Text(text = item.body)
            if (!item.read) {
                PrimaryButton(
                    text = stringResource(R.string.notifications_mark_read),
                    onClick = { onMarkRead(item.id) },
                )
            }
            HorizontalDivider()
        }
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
