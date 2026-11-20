package com.neighbortoolshare.feature.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.profile.domain.ProfileRepository
import com.neighbortoolshare.core.reputation.domain.ReputationBandResolver
import com.neighbortoolshare.core.reputation.domain.ReputationRepository
import com.neighbortoolshare.core.profile.domain.ProfileUpdate
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val displayName: String = "",
    val bio: String = "",
    val languageTag: String = "en",
    val searchRadiusKm: Int = 3,
    val verificationLabel: String = "",
    val reputationLabel: String = "",
    val errorMessage: String? = null,
    val saved: Boolean = false,
    val requiresSignIn: Boolean = false,
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val profileRepository: ProfileRepository,
    private val reputationRepository: ReputationRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                if (user == null) {
                    _uiState.value = ProfileUiState(isLoading = false, requiresSignIn = true)
                } else {
                    val base = user.toUiState()
                    when (val score = reputationRepository.getScore(user.id)) {
                        is AppResult.Success -> {
                            val band = ReputationBandResolver.resolve(score.value)
                            _uiState.value = base.copy(
                                reputationLabel = "${band.name}|${score.value.score}",
                            )
                        }
                        is AppResult.Failure -> _uiState.value = base
                    }
                }
            }
        }
    }

    fun onDisplayNameChange(value: String) {
        _uiState.update { it.copy(displayName = value, saved = false, errorMessage = null) }
    }

    fun onBioChange(value: String) {
        _uiState.update { it.copy(bio = value, saved = false, errorMessage = null) }
    }

    fun onLanguageSelected(tag: String) {
        _uiState.update { it.copy(languageTag = tag, saved = false, errorMessage = null) }
    }

    fun onRadiusChange(km: Int) {
        _uiState.update { it.copy(searchRadiusKm = km, saved = false, errorMessage = null) }
    }

    fun onSave() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null, saved = false) }
            val state = _uiState.value
            when (
                val result = profileRepository.updateProfile(
                    ProfileUpdate(
                        displayName = state.displayName,
                        bio = state.bio,
                        languageTag = state.languageTag,
                        searchRadiusKm = state.searchRadiusKm,
                    ),
                )
            ) {
                is AppResult.Success -> {
                    _uiState.value = result.value.toUiState().copy(saved = true, isSaving = false)
                }
                is AppResult.Failure -> {
                    _uiState.update {
                        it.copy(isSaving = false, errorMessage = result.error.message)
                    }
                }
            }
        }
    }

    private fun User.toUiState(): ProfileUiState =
        ProfileUiState(
            isLoading = false,
            displayName = displayName,
            bio = bio,
            languageTag = languageTag,
            searchRadiusKm = searchRadiusKm,
            verificationLabel = verificationLevel.name,
            requiresSignIn = false,
        )
}
