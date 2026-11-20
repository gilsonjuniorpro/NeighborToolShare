package com.neighbortoolshare.core.auth.domain

data class User(
    val id: String,
    val displayName: String,
    val email: String?,
    val phone: String?,
    val bio: String,
    val photoUrl: String?,
    val verificationLevel: VerificationLevel,
    val languageTag: String,
    val searchRadiusKm: Int,
)
