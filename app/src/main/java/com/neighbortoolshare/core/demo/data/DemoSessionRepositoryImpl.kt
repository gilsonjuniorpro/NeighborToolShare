package com.neighbortoolshare.core.demo.data

import com.neighbortoolshare.core.demo.domain.DemoProfile
import com.neighbortoolshare.core.demo.domain.DemoSessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoSessionRepositoryImpl @Inject constructor(
    private val preferences: DemoSessionPreferencesDataSource,
) : DemoSessionRepository {
    override val activeProfile: Flow<DemoProfile?> =
        preferences.activeProfileKey.map { DemoProfile.fromStorageKey(it) }

    override suspend fun setProfile(profile: DemoProfile) {
        preferences.setActiveProfileKey(profile.storageKey)
    }

    override suspend fun clearProfile() {
        preferences.clearActiveProfileKey()
    }
}
