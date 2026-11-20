package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.search.data.mock.MockSearchApi
import com.neighbortoolshare.core.search.domain.SearchRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SearchModule {
    @Binds
    @Singleton
    abstract fun bindSearchRepository(impl: MockSearchApi): SearchRepository
}
