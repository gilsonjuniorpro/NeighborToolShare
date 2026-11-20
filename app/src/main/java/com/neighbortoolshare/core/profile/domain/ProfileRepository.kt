package com.neighbortoolshare.core.profile.domain

import com.neighbortoolshare.core.auth.domain.User
import com.neighbortoolshare.core.result.AppResult

data class ProfileUpdate(
    val displayName: String,
    val bio: String,
    val languageTag: String,
    val searchRadiusKm: Int,
)

interface ProfileRepository {
    suspend fun updateProfile(update: ProfileUpdate): AppResult<User>
}
