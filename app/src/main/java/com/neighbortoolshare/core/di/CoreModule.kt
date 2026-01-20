package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.logging.AndroidAppLog
import com.neighbortoolshare.core.logging.AppLog
import com.neighbortoolshare.core.time.ClockProvider
import com.neighbortoolshare.core.time.SystemClockProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CoreModule {
    @Binds
    @Singleton
    abstract fun bindClockProvider(impl: SystemClockProvider): ClockProvider

    @Binds
    @Singleton
    abstract fun bindAppLog(impl: AndroidAppLog): AppLog
}
