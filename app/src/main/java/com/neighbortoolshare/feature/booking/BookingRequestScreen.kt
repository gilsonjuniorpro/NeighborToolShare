package com.neighbortoolshare.feature.booking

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
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun BookingRequestRoute(
    onBack: () -> Unit,
    viewModel: BookingRequestViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        BookingRequestUiState.LoadingItem -> LoadingContent(stringResource(R.string.booking_request_loading))
        is BookingRequestUiState.Error -> ErrorContent(state.message, onRetry = onBack)
        is BookingRequestUiState.Success -> BookingRequestSuccessScreen(
            booking = state.booking,
            onBack = onBack,
        )
        is BookingRequestUiState.Ready -> BookingRequestScreen(
            item = state.item,
            message = state.message,
            submitting = state.submitting,
            errorMessage = state.errorMessage,
            onMessageChange = viewModel::onMessageChange,
            onSubmit = viewModel::submit,
            onBack = onBack,
        )
    }
}

@Composable
fun BookingRequestScreen(
    item: ToolItemSummary,
    message: String,
    submitting: Boolean,
    errorMessage: String?,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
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
            text = stringResource(R.string.booking_request_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = item.title, style = MaterialTheme.typography.titleLarge)
        Text(text = stringResource(R.string.item_detail_daily_price))
        MoneyText(money = Money(item.dailyPriceMinor, item.currencyCode))
        Text(text = stringResource(R.string.item_detail_deposit))
        MoneyText(money = Money(item.depositMinor, item.currencyCode))
        OutlinedTextField(
            value = message,
            onValueChange = onMessageChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.booking_request_message_label)) },
            enabled = !submitting,
        )
        if (errorMessage != null) {
            Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        }
        PrimaryButton(
            text = stringResource(
                if (submitting) R.string.booking_request_submitting else R.string.booking_request_submit,
            ),
            onClick = onSubmit,
            enabled = !submitting,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}

@Composable
fun BookingRequestSuccessScreen(
    booking: Booking,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        EmptyContent(
            title = stringResource(R.string.booking_request_success_title),
            supporting = stringResource(R.string.booking_request_success_supporting),
        )
        Text(text = stringResource(R.string.booking_request_booking_id, booking.id))
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
