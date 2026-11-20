package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.checklist.data.mock.MockChecklistApi
import com.neighbortoolshare.core.checklist.domain.ChecklistRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ChecklistModule {
    @Binds
    @Singleton
    abstract fun bindChecklistRepository(impl: MockChecklistApi): ChecklistRepository
}
