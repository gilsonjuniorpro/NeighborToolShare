package com.neighbortoolshare.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.auth.domain.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RoleHubUiState(
    val user: User? = null,
)

@HiltViewModel
class RoleHubViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {
    val uiState: StateFlow<RoleHubUiState> = authRepository.currentUser
        .map { RoleHubUiState(user = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = RoleHubUiState(),
        )

    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
        }
    }
}
