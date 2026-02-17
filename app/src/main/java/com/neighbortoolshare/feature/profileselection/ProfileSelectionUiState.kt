package com.neighbortoolshare.feature.profileselection

data class ProfileSelectionUiState(
    val isLoading: Boolean = false,
    val isRestoring: Boolean = false,
    val restoreSucceeded: Boolean? = null,
    val restoreErrorMessage: String? = null,
)
