package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.wallet.data.mock.MockWalletApi
import com.neighbortoolshare.core.wallet.domain.WalletRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class WalletModule {
    @Binds
    @Singleton
    abstract fun bindWalletRepository(impl: MockWalletApi): WalletRepository
}
