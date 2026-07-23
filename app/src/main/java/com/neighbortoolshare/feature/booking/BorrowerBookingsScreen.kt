package com.neighbortoolshare.feature.booking

import androidx.compose.foundation.clickable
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
import com.neighbortoolshare.core.booking.domain.Booking
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun BorrowerBookingsRoute(
    onBack: () -> Unit,
    onSignIn: () -> Unit,
    onOpenBooking: (String) -> Unit,
    viewModel: BorrowerBookingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        BorrowerBookingsUiState.Loading -> LoadingContent(stringResource(R.string.borrower_bookings_loading))
        BorrowerBookingsUiState.SignedOut -> Column(Modifier.fillMaxSize().padding(24.dp)) {
            Text(text = stringResource(R.string.borrower_bookings_signed_out))
            PrimaryButton(text = stringResource(R.string.auth_sign_in_cta), onClick = onSignIn)
            PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
        }
        BorrowerBookingsUiState.Empty -> Column(Modifier.fillMaxSize()) {
            EmptyContent(
                title = stringResource(R.string.borrower_bookings_empty_title),
                supporting = stringResource(R.string.borrower_bookings_empty_supporting),
            )
            PrimaryButton(
                text = stringResource(R.string.action_back),
                onClick = onBack,
                modifier = Modifier.padding(24.dp),
            )
        }
        is BorrowerBookingsUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is BorrowerBookingsUiState.Content -> BorrowerBookingsScreen(
            bookings = state.bookings,
            onOpenBooking = onOpenBooking,
            onBack = onBack,
            onRetry = viewModel::refresh,
        )
    }
}

@Composable
fun BorrowerBookingsScreen(
    bookings: List<Booking>,
    onOpenBooking: (String) -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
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
            text = stringResource(R.string.borrower_bookings_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        bookings.forEach { booking ->
            Text(
                text = stringResource(
                    R.string.borrower_bookings_row,
                    booking.id,
                    booking.status.name,
                ),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.clickable { onOpenBooking(booking.id) },
            )
            MoneyText(money = booking.rentalTotal)
            HorizontalDivider()
        }
        PrimaryButton(text = stringResource(R.string.action_retry), onClick = onRetry)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
