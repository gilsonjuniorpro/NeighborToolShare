package com.neighbortoolshare.core.favorites

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.favorites.domain.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryFavoritesRepositoryTest {
    @Test
    fun toggleFavorite_addsAndRemoves() = runTest {
        val repo = InMemoryFavoritesRepository()
        repo.toggleFavorite("tool-1")
        assertThat(repo.isFavorite("tool-1")).isTrue()
        assertThat(repo.observeFavoriteIds().first()).contains("tool-1")
        repo.toggleFavorite("tool-1")
        assertThat(repo.isFavorite("tool-1")).isFalse()
    }

    private class InMemoryFavoritesRepository : FavoritesRepository {
        private val ids = MutableStateFlow<Set<String>>(emptySet())
        override fun observeFavoriteIds(): Flow<Set<String>> = ids
        override suspend fun toggleFavorite(itemId: String) {
            ids.value = if (itemId in ids.value) ids.value - itemId else ids.value + itemId
        }
        override suspend fun isFavorite(itemId: String): Boolean = itemId in ids.value
    }
}
