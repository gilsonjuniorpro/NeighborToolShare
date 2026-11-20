package com.neighbortoolshare.feature.disputes

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.disputes.domain.DisputeRepository
import com.neighbortoolshare.core.disputes.domain.OpenDisputeRequest
import com.neighbortoolshare.core.navigation.OpenDisputeRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OpenDisputeViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val disputeRepository: DisputeRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<OpenDisputeRoute>()
    private val _uiState = MutableStateFlow<OpenDisputeUiState>(OpenDisputeUiState.Form())
    val uiState: StateFlow<OpenDisputeUiState> = _uiState.asStateFlow()

    fun onReasonChange(value: String) {
        val current = _uiState.value as? OpenDisputeUiState.Form ?: return
        _uiState.value = current.copy(reason = value, errorMessage = null)
    }

    fun submit() {
        val current = _uiState.value as? OpenDisputeUiState.Form ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(submitting = true, errorMessage = null)
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = current.copy(submitting = false, errorMessage = "Sign in required")
                return@launch
            }
            if (current.reason.isBlank()) {
                _uiState.value = current.copy(submitting = false, errorMessage = "Reason required")
                return@launch
            }
            when (
                val result = disputeRepository.open(
                    OpenDisputeRequest(
                        bookingId = route.bookingId,
                        openedByUserId = user.id,
                        reason = current.reason.trim(),
                    ),
                )
            ) {
                is AppResult.Success -> _uiState.value = OpenDisputeUiState.Success(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(submitting = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
