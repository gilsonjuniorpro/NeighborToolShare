package com.neighbortoolshare.core.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import com.neighbortoolshare.core.favorites.data.FavoritesDataStore
import com.neighbortoolshare.core.favorites.data.FavoritesDataStore.Companion.FAVORITES_DATA_STORE
import com.neighbortoolshare.core.favorites.domain.FavoritesRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class FavoritesBindingsModule {
    @Binds
    @Singleton
    abstract fun bindFavoritesRepository(impl: FavoritesDataStore): FavoritesRepository
}

@Module
@InstallIn(SingletonComponent::class)
object FavoritesProvidesModule {
    @Provides
    @Singleton
    @Named(FAVORITES_DATA_STORE)
    fun provideFavoritesDataStore(
        @ApplicationContext context: Context,
    ): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile(FAVORITES_DATA_STORE) },
        )
}
