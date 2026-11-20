package com.neighbortoolshare.core.neighborhood.domain

import com.neighbortoolshare.core.result.AppResult

data class NeighborhoodGroup(
    val id: String,
    val name: String,
    val cityLabel: String,
    val memberCount: Int,
    val trustHint: String,
)

interface NeighborhoodRepository {
    suspend fun listGroups(): AppResult<List<NeighborhoodGroup>>
}
