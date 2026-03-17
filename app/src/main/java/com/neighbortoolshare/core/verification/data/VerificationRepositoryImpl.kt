package com.neighbortoolshare.core.verification.data

import com.neighbortoolshare.core.auth.data.AuthSessionPreferencesDataSource
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.auth.domain.VerificationLevel
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.verification.domain.VerificationRepository
import kotlinx.coroutines.flow.first
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VerificationRepositoryImpl @Inject constructor(
    private val authRepository: AuthRepository,
    private val sessionPreferences: AuthSessionPreferencesDataSource,
    private val simulator: DemoNetworkSimulator,
    private val json: Json,
) : VerificationRepository {
    override suspend fun submitAddressVerification(userId: String): AppResult<User> =
        advance(userId, VerificationLevel.ADDRESS_VERIFIED)

    override suspend fun submitIdVerification(userId: String): AppResult<User> =
        advance(userId, VerificationLevel.ID_VERIFIED)

    override fun canAccessHighRiskItem(level: VerificationLevel): Boolean =
        level == VerificationLevel.ID_VERIFIED || level == VerificationLevel.TRUSTED_NEIGHBOR

    private suspend fun advance(userId: String, target: VerificationLevel): AppResult<User> {
        val current = authRepository.currentUser.first()
            ?: return AppResult.failure(AppError.Unauthorized())
        if (current.id != userId) {
            return AppResult.failure(AppError.Unauthorized())
        }
        return simulator.run {
            val nextLevel = maxOf(current.verificationLevel, target, compareBy { it.ordinal })
            val updated = current.copy(verificationLevel = nextLevel)
            sessionPreferences.setActiveUserJson(json.encodeToString(updated.toSessionDto()))
            updated
        }
    }
}

@Serializable
private data class UserSessionDto(
    val id: String,
    val displayName: String,
    val email: String? = null,
    val phone: String? = null,
    val bio: String = "",
    val photoUrl: String? = null,
    val verificationLevel: String = "NONE",
    val languageTag: String = "en",
    val searchRadiusKm: Int = 3,
)

private fun User.toSessionDto(): UserSessionDto =
    UserSessionDto(
        id = id,
        displayName = displayName,
        email = email,
        phone = phone,
        bio = bio,
        photoUrl = photoUrl,
        verificationLevel = verificationLevel.name,
        languageTag = languageTag,
        searchRadiusKm = searchRadiusKm,
    )
