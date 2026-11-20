package com.neighbortoolshare.core.auth.data.dto

data class UserDto(
    val id: String,
    val displayName: String,
    val email: String?,
    val phone: String?,
    val bio: String,
    val photoUrl: String?,
    val verificationLevel: String,
    val languageTag: String,
    val searchRadiusKm: Int,
)
