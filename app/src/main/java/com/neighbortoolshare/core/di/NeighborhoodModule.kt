package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.neighborhood.data.mock.MockNeighborhoodApi
import com.neighbortoolshare.core.neighborhood.domain.NeighborhoodRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NeighborhoodModule {
    @Binds
    @Singleton
    abstract fun bindNeighborhoodRepository(
        impl: MockNeighborhoodApi,
    ): NeighborhoodRepository
}
