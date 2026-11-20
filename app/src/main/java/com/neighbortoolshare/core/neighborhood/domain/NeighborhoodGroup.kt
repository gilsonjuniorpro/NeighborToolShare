package com.neighbortoolshare.core.neighborhood.domain

data class NeighborhoodGroup(
    val id: String,
    val name: String,
    val cityLabel: String,
    val memberCount: Int,
    val trustHint: String,
)

interface NeighborhoodRepository {
    suspend fun listGroups(): List<NeighborhoodGroup>
}
