package com.neighbortoolshare.feature.booking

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
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.booking.domain.BookingStatus
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun BookingDetailRoute(
    onBack: () -> Unit,
    onOpenPickup: (String) -> Unit,
    onOpenReturn: (String) -> Unit,
    onOpenDeposit: (String) -> Unit,
    onOpenDispute: (String) -> Unit,
    onOpenChat: (String) -> Unit,
    onOpenActiveLoan: (String) -> Unit,
    viewModel: BookingDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        BookingDetailUiState.Loading -> LoadingContent(stringResource(R.string.booking_detail_loading))
        is BookingDetailUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is BookingDetailUiState.Content -> BookingDetailScreen(
            booking = state.booking,
            busy = state.busy,
            actionError = state.actionError,
            onReady = viewModel::markReadyForPickup,
            onStart = viewModel::startActive,
            onReturnPending = viewModel::markReturnPending,
            onComplete = viewModel::complete,
            onOpenPickup = { onOpenPickup(state.booking.id) },
            onOpenReturn = { onOpenReturn(state.booking.id) },
            onOpenDeposit = { onOpenDeposit(state.booking.id) },
            onOpenDispute = { onOpenDispute(state.booking.id) },
            onOpenChat = { onOpenChat(state.booking.id) },
            onOpenActiveLoan = { onOpenActiveLoan(state.booking.id) },
            onBack = onBack,
        )
    }
}

@Composable
fun BookingDetailScreen(
    booking: Booking,
    busy: Boolean,
    actionError: String?,
    onReady: () -> Unit,
    onStart: () -> Unit,
    onReturnPending: () -> Unit,
    onComplete: () -> Unit,
    onOpenPickup: () -> Unit,
    onOpenReturn: () -> Unit,
    onOpenDeposit: () -> Unit,
    onOpenDispute: () -> Unit,
    onOpenChat: () -> Unit,
    onOpenActiveLoan: () -> Unit,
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
            text = stringResource(R.string.booking_detail_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = booking.id, style = MaterialTheme.typography.titleMedium)
        Text(text = stringResource(R.string.booking_detail_status, booking.status.name))
        MoneyText(money = booking.rentalTotal)
        MoneyText(money = booking.depositAmount)
        if (actionError != null) {
            Text(text = actionError, color = MaterialTheme.colorScheme.error)
        }
        if (booking.status == BookingStatus.CONFIRMED) {
            PrimaryButton(text = stringResource(R.string.booking_detail_ready), onClick = onReady, enabled = !busy)
        }
        if (booking.status == BookingStatus.READY_FOR_PICKUP) {
            PrimaryButton(text = stringResource(R.string.booking_detail_open_pickup), onClick = onOpenPickup)
            PrimaryButton(text = stringResource(R.string.booking_detail_start), onClick = onStart, enabled = !busy)
        }
        if (booking.status == BookingStatus.ACTIVE) {
            PrimaryButton(text = stringResource(R.string.booking_detail_open_active_loan), onClick = onOpenActiveLoan)
            PrimaryButton(text = stringResource(R.string.booking_detail_return), onClick = onReturnPending, enabled = !busy)
        }
        if (booking.status == BookingStatus.RETURN_PENDING) {
            PrimaryButton(text = stringResource(R.string.booking_detail_open_return), onClick = onOpenReturn)
            PrimaryButton(text = stringResource(R.string.booking_detail_open_deposit), onClick = onOpenDeposit)
            PrimaryButton(text = stringResource(R.string.booking_detail_complete), onClick = onComplete, enabled = !busy)
        }
        PrimaryButton(text = stringResource(R.string.booking_detail_open_dispute), onClick = onOpenDispute)
        PrimaryButton(text = stringResource(R.string.booking_detail_open_chat), onClick = onOpenChat)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
