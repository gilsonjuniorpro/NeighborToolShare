package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.notifications.data.mock.MockNotificationApi
import com.neighbortoolshare.core.notifications.domain.NotificationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NotificationModule {
    @Binds
    @Singleton
    abstract fun bindNotificationRepository(impl: MockNotificationApi): NotificationRepository
}
