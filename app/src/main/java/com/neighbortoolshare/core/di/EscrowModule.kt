package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.escrow.data.mock.MockDepositApi
import com.neighbortoolshare.core.escrow.domain.DepositRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class EscrowModule {
    @Binds
    @Singleton
    abstract fun bindDepositRepository(impl: MockDepositApi): DepositRepository
}
