package com.neighbortoolshare.feature.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.neighbortoolshare.core.chat.domain.ChatMessage
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun ChatRoute(
    onBack: () -> Unit,
    viewModel: ChatViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        ChatUiState.Loading -> LoadingContent(stringResource(R.string.chat_loading))
        is ChatUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is ChatUiState.Content -> ChatScreen(
            messages = state.messages,
            draft = state.draft,
            sending = state.sending,
            errorMessage = state.errorMessage,
            onDraftChange = viewModel::onDraftChange,
            onSend = viewModel::send,
            onBack = onBack,
        )
    }
}

@Composable
fun ChatScreen(
    messages: List<ChatMessage>,
    draft: String,
    sending: Boolean,
    errorMessage: String?,
    onDraftChange: (String) -> Unit,
    onSend: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.chat_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        if (messages.isEmpty()) {
            Text(text = stringResource(R.string.chat_empty))
        } else {
            messages.forEach { message ->
                Text(text = "${message.senderUserId}: ${message.body}")
            }
        }
        OutlinedTextField(
            value = draft,
            onValueChange = onDraftChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.chat_input_label)) },
            enabled = !sending,
        )
        if (errorMessage != null) Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        PrimaryButton(text = stringResource(R.string.chat_send), onClick = onSend, enabled = !sending)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
