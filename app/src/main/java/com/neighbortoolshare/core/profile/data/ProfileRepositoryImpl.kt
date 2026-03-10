package com.neighbortoolshare.core.profile.data

import com.neighbortoolshare.core.auth.data.AuthSessionPreferencesDataSource
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.profile.domain.ProfileRepository
import com.neighbortoolshare.core.profile.domain.ProfileUpdate
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.first
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepositoryImpl @Inject constructor(
    private val authRepository: AuthRepository,
    private val sessionPreferences: AuthSessionPreferencesDataSource,
    private val simulator: DemoNetworkSimulator,
    private val json: Json,
) : ProfileRepository {
    override suspend fun updateProfile(update: ProfileUpdate): AppResult<User> {
        val current = authRepository.currentUser.first()
            ?: return AppResult.failure(AppError.Unauthorized(message = "Sign in required"))
        if (update.displayName.isBlank()) {
            return AppResult.failure(
                AppError.Validation(message = "Display name is required", field = "displayName"),
            )
        }
        if (update.searchRadiusKm !in 1..25) {
            return AppResult.failure(
                AppError.Validation(message = "Radius must be between 1 and 25 km", field = "searchRadiusKm"),
            )
        }
        return simulator.run {
            val updated = current.copy(
                displayName = update.displayName.trim(),
                bio = update.bio.trim(),
                languageTag = update.languageTag,
                searchRadiusKm = update.searchRadiusKm,
            )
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
