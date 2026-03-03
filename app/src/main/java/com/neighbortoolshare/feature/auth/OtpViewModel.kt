package com.neighbortoolshare.feature.auth

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.navigation.OtpRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OtpViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<OtpRoute>()

    private val _uiState = MutableStateFlow(
        OtpUiState(
            challengeId = route.challengeId,
            maskedDestination = route.maskedDestination,
            demoCodeHint = route.demoCodeHint,
            code = route.demoCodeHint,
        ),
    )
    val uiState: StateFlow<OtpUiState> = _uiState.asStateFlow()

    fun onCodeChange(value: String) {
        _uiState.update { it.copy(code = value.filter { ch -> ch.isDigit() }.take(6), errorMessage = null) }
    }

    fun onVerify() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true, errorMessage = null) }
            when (
                val result = authRepository.verifyOtp(
                    challengeId = _uiState.value.challengeId,
                    code = _uiState.value.code,
                )
            ) {
                is AppResult.Success -> {
                    _uiState.update {
                        it.copy(isSubmitting = false, signedInUser = result.value)
                    }
                }
                is AppResult.Failure -> {
                    _uiState.update {
                        it.copy(isSubmitting = false, errorMessage = result.error.message)
                    }
                }
            }
        }
    }
}
