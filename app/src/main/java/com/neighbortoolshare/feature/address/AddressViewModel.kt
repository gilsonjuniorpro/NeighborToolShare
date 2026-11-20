package com.neighbortoolshare.feature.address

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neighbortoolshare.core.address.domain.Address
import com.neighbortoolshare.core.address.domain.AddressRepository
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddressUiState(
    val isLoading: Boolean = true,
    val requiresSignIn: Boolean = false,
    val savedAddresses: List<Address> = emptyList(),
    val pinOptions: List<Address> = emptyList(),
    val selectedPinId: String? = null,
    val previewNeighborhood: String? = null,
    val previewExactHidden: Boolean = true,
    val saved: Boolean = false,
    val errorMessage: String? = null,
)

@HiltViewModel
class AddressViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val addressRepository: AddressRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddressUiState())
    val uiState: StateFlow<AddressUiState> = _uiState.asStateFlow()

    private var userId: String? = null
    private var observeJob: Job? = null

    init {
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                observeJob?.cancel()
                if (user == null) {
                    userId = null
                    _uiState.value = AddressUiState(isLoading = false, requiresSignIn = true)
                    return@collect
                }
                userId = user.id
                refresh(user.id)
            }
        }
    }

    fun onSelectPin(address: Address) {
        val privacy = addressRepository.privacyView(address, bookingConfirmed = false)
        _uiState.update {
            it.copy(
                selectedPinId = address.id,
                previewNeighborhood = "${privacy.neighborhoodLabel}, ${privacy.city}",
                previewExactHidden = privacy.exactStreetLine == null,
                saved = false,
            )
        }
    }

    fun onSaveSelected() {
        val uid = userId ?: return
        val pin = _uiState.value.pinOptions.firstOrNull { it.id == _uiState.value.selectedPinId }
            ?: return
        viewModelScope.launch {
            when (val result = addressRepository.saveAddress(uid, pin.copy(id = ""))) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(saved = true, errorMessage = null) }
                    refresh(uid)
                }
                is AppResult.Failure -> {
                    _uiState.update { it.copy(errorMessage = result.error.message, saved = false) }
                }
            }
        }
    }

    private fun refresh(userId: String) {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, requiresSignIn = false) }
            val pins = when (val result = addressRepository.listSeededPins()) {
                is AppResult.Success -> result.value
                is AppResult.Failure -> emptyList()
            }
            addressRepository.observeAddresses(userId).collect { saved ->
                val selected = _uiState.value.selectedPinId ?: pins.firstOrNull()?.id
                val selectedPin = pins.firstOrNull { it.id == selected } ?: pins.firstOrNull()
                val privacy = selectedPin?.let {
                    addressRepository.privacyView(it, bookingConfirmed = false)
                }
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        savedAddresses = saved,
                        pinOptions = pins,
                        selectedPinId = selected,
                        previewNeighborhood = privacy?.let { view ->
                            "${view.neighborhoodLabel}, ${view.city}"
                        },
                        previewExactHidden = privacy?.exactStreetLine == null,
                    )
                }
            }
        }
    }
}
