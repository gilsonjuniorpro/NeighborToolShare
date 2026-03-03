package com.neighbortoolshare.core.auth.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton

@Singleton
class AuthSessionPreferencesDataSource @Inject constructor(
    @Named(AUTH_SESSION_DATA_STORE)
    private val dataStore: DataStore<Preferences>,
) {
    val activeUserJson: Flow<String?> = dataStore.data.map { preferences ->
        preferences[Keys.ACTIVE_USER_JSON]
    }

    suspend fun setActiveUserJson(json: String) {
        dataStore.edit { preferences ->
            preferences[Keys.ACTIVE_USER_JSON] = json
        }
    }

    suspend fun clear() {
        dataStore.edit { preferences ->
            preferences.remove(Keys.ACTIVE_USER_JSON)
        }
    }

    private object Keys {
        val ACTIVE_USER_JSON = stringPreferencesKey("auth_active_user_json")
    }

    companion object {
        const val AUTH_SESSION_DATA_STORE = "auth_session"
    }
}
