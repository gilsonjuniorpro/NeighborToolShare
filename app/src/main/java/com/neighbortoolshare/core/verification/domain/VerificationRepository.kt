package com.neighbortoolshare.core.verification.domain

import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.auth.domain.VerificationLevel
import com.neighbortoolshare.core.result.AppResult

interface VerificationRepository {
    suspend fun submitAddressVerification(userId: String): AppResult<User>
    suspend fun submitIdVerification(userId: String): AppResult<User>
    fun canAccessHighRiskItem(level: VerificationLevel): Boolean
}
