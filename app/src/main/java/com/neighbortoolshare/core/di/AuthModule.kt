package com.neighbortoolshare.core.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import com.neighbortoolshare.core.auth.data.AuthDataSource
import com.neighbortoolshare.core.auth.data.AuthRepositoryImpl
import com.neighbortoolshare.core.auth.data.AuthSessionPreferencesDataSource
import com.neighbortoolshare.core.auth.data.AuthSessionPreferencesDataSource.Companion.AUTH_SESSION_DATA_STORE
import com.neighbortoolshare.core.auth.data.mock.MockAuthApi
import com.neighbortoolshare.core.auth.domain.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthBindingsModule {
    @Binds
    @Singleton
    abstract fun bindAuthDataSource(impl: MockAuthApi): AuthDataSource

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}

@Module
@InstallIn(SingletonComponent::class)
object AuthProvidesModule {
    @Provides
    @Singleton
    @Named(AUTH_SESSION_DATA_STORE)
    fun provideAuthSessionDataStore(
        @ApplicationContext context: Context,
    ): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(
            produceFile = { context.preferencesDataStoreFile(AUTH_SESSION_DATA_STORE) },
        )

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }
}
