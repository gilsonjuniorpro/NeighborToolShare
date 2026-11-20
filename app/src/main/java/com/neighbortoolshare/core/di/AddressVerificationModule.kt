package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.address.data.mock.MockAddressApi
import com.neighbortoolshare.core.address.domain.AddressRepository
import com.neighbortoolshare.core.verification.data.VerificationRepositoryImpl
import com.neighbortoolshare.core.verification.domain.VerificationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AddressVerificationModule {
    @Binds
    @Singleton
    abstract fun bindAddressRepository(impl: MockAddressApi): AddressRepository

    @Binds
    @Singleton
    abstract fun bindVerificationRepository(impl: VerificationRepositoryImpl): VerificationRepository
}
