package com.neighbortoolshare.core.auth.data

import com.neighbortoolshare.core.auth.data.dto.UserDto
import com.neighbortoolshare.core.result.AppResult

interface AuthDataSource {
    suspend fun requestOtp(identifier: String): AppResult<OtpChallengeDto>
    suspend fun verifyOtp(challengeId: String, code: String): AppResult<UserDto>
}

data class OtpChallengeDto(
    val challengeId: String,
    val maskedDestination: String,
    val demoCodeHint: String,
)
