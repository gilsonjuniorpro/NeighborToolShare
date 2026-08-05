package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.chat.data.mock.MockChatApi
import com.neighbortoolshare.core.chat.domain.ChatRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ChatModule {
    @Binds
    @Singleton
    abstract fun bindChatRepository(impl: MockChatApi): ChatRepository
}
