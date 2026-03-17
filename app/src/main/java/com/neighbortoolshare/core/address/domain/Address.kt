package com.neighbortoolshare.core.address.domain

data class Address(
    val id: String,
    val label: String,
    val streetLine: String,
    val neighborhoodLabel: String,
    val city: String,
    val latitude: Double,
    val longitude: Double,
    val isExactHidden: Boolean = true,
)

data class AddressPrivacyView(
    val neighborhoodLabel: String,
    val city: String,
    val approximateDistanceKm: Double?,
    val exactStreetLine: String?,
)
