package com.neighbortoolshare.feature.auth

import com.neighbortoolshare.core.auth.domain.User

data class SignInUiState(
    val identifier: String = "ava@neighbor.demo",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
)

data class OtpUiState(
    val challengeId: String = "",
    val maskedDestination: String = "",
    val demoCodeHint: String = "",
    val code: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
    val signedInUser: User? = null,
)
