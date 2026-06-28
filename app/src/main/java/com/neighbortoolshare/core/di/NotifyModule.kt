package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.notify.data.mock.MockAvailabilityAlertApi
import com.neighbortoolshare.core.notify.domain.AvailabilityAlertRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NotifyModule {
    @Binds
    @Singleton
    abstract fun bindAvailabilityAlertRepository(
        impl: MockAvailabilityAlertApi,
    ): AvailabilityAlertRepository
}
