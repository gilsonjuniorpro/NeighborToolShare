package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.booking.data.mock.MockBookingApi
import com.neighbortoolshare.core.booking.domain.BookingRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class BookingModule {
    @Binds
    @Singleton
    abstract fun bindBookingRepository(impl: MockBookingApi): BookingRepository
}
