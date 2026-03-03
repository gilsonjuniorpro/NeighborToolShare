package com.neighbortoolshare.core.auth.data

import com.neighbortoolshare.core.auth.data.dto.UserDto
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.auth.domain.OtpChallenge
import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.auth.domain.VerificationLevel
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val dataSource: AuthDataSource,
    private val sessionPreferences: AuthSessionPreferencesDataSource,
    private val json: Json,
) : AuthRepository {
    override val currentUser: Flow<User?> =
        sessionPreferences.activeUserJson.map { encoded ->
            encoded?.let { runCatching { json.decodeFromString<UserSessionDto>(it).toUser() }.getOrNull() }
        }

    override suspend fun requestOtp(identifier: String): AppResult<OtpChallenge> =
        dataSource.requestOtp(identifier).map { dto ->
            OtpChallenge(
                challengeId = dto.challengeId,
                maskedDestination = dto.maskedDestination,
                demoCodeHint = dto.demoCodeHint,
            )
        }

    override suspend fun verifyOtp(challengeId: String, code: String): AppResult<User> {
        val result = dataSource.verifyOtp(challengeId, code)
        return when (result) {
            is AppResult.Failure -> result
            is AppResult.Success -> {
                val user = result.value.toUser()
                sessionPreferences.setActiveUserJson(json.encodeToString(user.toSessionDto()))
                AppResult.success(user)
            }
        }
    }

    override suspend fun signOut(): AppResult<Unit> {
        sessionPreferences.clear()
        return AppResult.success(Unit)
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

private fun UserDto.toUser(): User =
    User(
        id = id,
        displayName = displayName,
        email = email,
        phone = phone,
        bio = bio,
        photoUrl = photoUrl,
        verificationLevel = VerificationLevel.entries
            .firstOrNull { it.name == verificationLevel }
            ?: VerificationLevel.NONE,
        languageTag = languageTag,
        searchRadiusKm = searchRadiusKm,
    )

private fun UserSessionDto.toUser(): User =
    User(
        id = id,
        displayName = displayName,
        email = email,
        phone = phone,
        bio = bio,
        photoUrl = photoUrl,
        verificationLevel = VerificationLevel.entries
            .firstOrNull { it.name == verificationLevel }
            ?: VerificationLevel.NONE,
        languageTag = languageTag,
        searchRadiusKm = searchRadiusKm,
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
