package com.neighbortoolshare.core.favorites.domain

import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun observeFavoriteIds(): Flow<Set<String>>
    suspend fun toggleFavorite(itemId: String)
    suspend fun isFavorite(itemId: String): Boolean
}
