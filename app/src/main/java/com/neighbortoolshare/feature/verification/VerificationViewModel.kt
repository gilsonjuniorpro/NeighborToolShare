package com.neighbortoolshare.feature.verification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.auth.domain.VerificationLevel
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.verification.domain.VerificationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class VerificationUiState(
    val isLoading: Boolean = true,
    val requiresSignIn: Boolean = false,
    val level: VerificationLevel = VerificationLevel.NONE,
    val canAccessHighRisk: Boolean = false,
    val isSubmitting: Boolean = false,
    val updated: Boolean = false,
    val errorMessage: String? = null,
)

@HiltViewModel
class VerificationViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val verificationRepository: VerificationRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(VerificationUiState())
    val uiState: StateFlow<VerificationUiState> = _uiState.asStateFlow()

    private var userId: String? = null

    init {
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                if (user == null) {
                    userId = null
                    _uiState.value = VerificationUiState(isLoading = false, requiresSignIn = true)
                } else {
                    userId = user.id
                    applyUser(user, updated = false)
                }
            }
        }
    }

    fun verifyAddress() = submit { verificationRepository.submitAddressVerification(it) }

    fun verifyId() = submit { verificationRepository.submitIdVerification(it) }

    private fun submit(block: suspend (String) -> AppResult<User>) {
        val uid = userId ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true, errorMessage = null, updated = false) }
            when (val result = block(uid)) {
                is AppResult.Success -> applyUser(result.value, updated = true)
                is AppResult.Failure -> {
                    _uiState.update {
                        it.copy(isSubmitting = false, errorMessage = result.error.message)
                    }
                }
            }
        }
    }

    private fun applyUser(user: User, updated: Boolean) {
        _uiState.value = VerificationUiState(
            isLoading = false,
            level = user.verificationLevel,
            canAccessHighRisk = verificationRepository.canAccessHighRiskItem(user.verificationLevel),
            updated = updated,
        )
    }
}
