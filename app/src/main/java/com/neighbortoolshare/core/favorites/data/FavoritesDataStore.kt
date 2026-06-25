package com.neighbortoolshare.core.favorites.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.neighbortoolshare.core.favorites.domain.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton

@Singleton
class FavoritesDataStore @Inject constructor(
    @Named(FAVORITES_DATA_STORE) private val dataStore: DataStore<Preferences>,
) : FavoritesRepository {
    override fun observeFavoriteIds(): Flow<Set<String>> =
        dataStore.data.map { prefs -> prefs[KEY] ?: emptySet() }

    override suspend fun toggleFavorite(itemId: String) {
        dataStore.edit { prefs ->
            val current = prefs[KEY] ?: emptySet()
            prefs[KEY] = if (itemId in current) current - itemId else current + itemId
        }
    }

    override suspend fun isFavorite(itemId: String): Boolean =
        itemId in (dataStore.data.first()[KEY] ?: emptySet())

    companion object {
        const val FAVORITES_DATA_STORE = "favorites"
        private val KEY = stringSetPreferencesKey("favorite_item_ids")
    }
}
