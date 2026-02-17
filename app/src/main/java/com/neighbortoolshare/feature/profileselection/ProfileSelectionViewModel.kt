package com.neighbortoolshare.feature.profileselection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.demo.domain.DemoProfile
import com.neighbortoolshare.core.demo.domain.DemoScenarioRepository
import com.neighbortoolshare.core.demo.domain.DemoSessionRepository
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileSelectionViewModel @Inject constructor(
    private val demoSessionRepository: DemoSessionRepository,
    private val demoScenarioRepository: DemoScenarioRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileSelectionUiState())
    val uiState: StateFlow<ProfileSelectionUiState> = _uiState.asStateFlow()

    fun onProfileSelected(profile: DemoProfile) {
        viewModelScope.launch {
            demoSessionRepository.setProfile(profile)
        }
    }

    fun onRestoreDemo() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isRestoring = true,
                    restoreSucceeded = null,
                    restoreErrorMessage = null,
                )
            }
            val result = demoScenarioRepository.restoreDemoData()
            _uiState.update {
                when (result) {
                    is AppResult.Success -> it.copy(
                        isRestoring = false,
                        restoreSucceeded = true,
                        restoreErrorMessage = null,
                    )
                    is AppResult.Failure -> it.copy(
                        isRestoring = false,
                        restoreSucceeded = false,
                        restoreErrorMessage = result.error.message,
                    )
                }
            }
        }
    }
}
