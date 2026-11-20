package com.neighbortoolshare.core.auth.domain

import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<User?>

    suspend fun requestOtp(identifier: String): AppResult<OtpChallenge>
    suspend fun verifyOtp(challengeId: String, code: String): AppResult<User>
    suspend fun signOut(): AppResult<Unit>
}

data class OtpChallenge(
    val challengeId: String,
    val maskedDestination: String,
    /** Demo-only hint shown in UI so presenters know the fixed code. */
    val demoCodeHint: String,
)
