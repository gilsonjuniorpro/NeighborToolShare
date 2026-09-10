package com.neighbortoolshare.feature.booking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import com.neighbortoolshare.core.booking.domain.ActiveLoanReminder
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun ActiveLoanRoute(
    onBack: () -> Unit,
    viewModel: ActiveLoanViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        ActiveLoanUiState.Loading -> LoadingContent(stringResource(R.string.active_loan_loading))
        is ActiveLoanUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is ActiveLoanUiState.Content -> ActiveLoanScreen(
            booking = state.booking,
            reminder = state.reminder,
            busy = state.busy,
            actionError = state.actionError,
            extendSuccess = state.extendSuccess,
            onExtend = viewModel::requestOneDayExtension,
            onBack = onBack,
        )
    }
}

@Composable
fun ActiveLoanScreen(
    booking: Booking,
    reminder: ActiveLoanReminder,
    busy: Boolean,
    actionError: String?,
    extendSuccess: Boolean,
    onExtend: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.active_loan_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = booking.id, style = MaterialTheme.typography.titleMedium)
        if (reminder.overdue) {
            Text(
                text = stringResource(R.string.active_loan_overdue),
                color = MaterialTheme.colorScheme.error,
            )
        } else {
            Text(text = stringResource(R.string.active_loan_hours_left, reminder.hoursRemaining))
        }
        if (extendSuccess) {
            Text(text = stringResource(R.string.active_loan_extend_success))
        }
        if (actionError != null) {
            Text(text = actionError, color = MaterialTheme.colorScheme.error)
        }
        PrimaryButton(
            text = stringResource(R.string.active_loan_extend),
            onClick = onExtend,
            enabled = !busy,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
