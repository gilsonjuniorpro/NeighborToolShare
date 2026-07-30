package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.reputation.data.mock.MockReputationApi
import com.neighbortoolshare.core.reputation.domain.ReputationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ReputationModule {
    @Binds
    @Singleton
    abstract fun bindReputationRepository(impl: MockReputationApi): ReputationRepository
}
