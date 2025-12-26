package com.example.lewis.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_tokens")

@Singleton
class TokenManager @Inject constructor(
    private val context: Context
) {

    companion object {
        private val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
        private val USER_ID_KEY = stringPreferencesKey("user_id")
        private val USER_NAME_KEY = stringPreferencesKey("user_name")
        private val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        private val IS_LOGGED_IN_KEY = stringPreferencesKey("is_logged_in")
    }

    suspend fun saveLoginData(token: String, userId: String, userName: String, userEmail: String) {
        context.dataStore.edit { preferences ->
            preferences[ACCESS_TOKEN_KEY] = token
            preferences[USER_ID_KEY] = userId
            preferences[USER_NAME_KEY] = userName
            preferences[USER_EMAIL_KEY] = userEmail
            preferences[IS_LOGGED_IN_KEY] = "true"
        }
    }

    fun getToken(): Flow<String> {
        return context.dataStore.data.map { preferences ->
            preferences[ACCESS_TOKEN_KEY] ?: ""
        }
    }

    suspend fun hasToken(): Boolean {
        return context.dataStore.data.map { preferences ->
            preferences[ACCESS_TOKEN_KEY]?.isNotEmpty() ?: false
        }.first()
    }

    //get user data as individual flows
    fun getUserName() : Flow<String>{
        return context.dataStore.data.map { preferences ->
            preferences[USER_NAME_KEY] ?: ""
        }
    }

    fun getUserEmail() : Flow<String>{
        return context.dataStore.data.map { preferences ->
            preferences[USER_EMAIL_KEY] ?: ""
        }
    }

    fun getUserId() : Flow<String>{
        return context.dataStore.data.map { preferences ->
            preferences[USER_ID_KEY] ?: ""
        }
    }

    //Get all user data as a map
    suspend fun getUserData(): Map<String, String> {
        return context.dataStore.data.map { preferences ->
            mapOf(
                "id" to (preferences[USER_ID_KEY] ?: ""),
                "name" to (preferences[USER_NAME_KEY] ?: ""),
                "email" to (preferences[USER_EMAIL_KEY] ?: "")
            )
        }.first()
    }

    // Get all user data as a single flow
    fun getUserDataFlow(): Flow<Map<String, String>> {
        return context.dataStore.data.map { preferences ->
            mapOf(
                "id" to (preferences[USER_ID_KEY] ?: ""),
                "name" to (preferences[USER_NAME_KEY] ?: ""),
                "email" to (preferences[USER_EMAIL_KEY] ?: "")
            )
        }
    }



    suspend fun clearLoginData() {
        context.dataStore.edit { preferences ->
            preferences.remove(ACCESS_TOKEN_KEY)
            preferences.remove(USER_ID_KEY)
            preferences.remove(USER_NAME_KEY)
            preferences.remove(USER_EMAIL_KEY)
            preferences.remove(IS_LOGGED_IN_KEY)
        }
    }
}