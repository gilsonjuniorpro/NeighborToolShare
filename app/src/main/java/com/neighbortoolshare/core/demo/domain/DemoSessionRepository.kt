package com.neighbortoolshare.core.demo.domain

import kotlinx.coroutines.flow.Flow

interface DemoSessionRepository {
    val activeProfile: Flow<DemoProfile?>
    suspend fun setProfile(profile: DemoProfile)
    suspend fun clearProfile()
}
