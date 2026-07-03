package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.disputes.data.mock.MockDisputeApi
import com.neighbortoolshare.core.disputes.domain.DisputeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DisputeModule {
    @Binds
    @Singleton
    abstract fun bindDisputeRepository(impl: MockDisputeApi): DisputeRepository
}
