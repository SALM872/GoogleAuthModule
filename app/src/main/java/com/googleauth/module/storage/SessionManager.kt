package com.googleauth.module.storage

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "google_auth_session"
)

class SessionManager(
    private val context: Context
) {

    companion object {

        private val IS_LOGGED_IN =
            booleanPreferencesKey(
                "is_logged_in"
            )

    }

    suspend fun saveLoginState(
        isLoggedIn: Boolean
    ) {

        context.dataStore.edit {

            it[IS_LOGGED_IN] =
                isLoggedIn

        }

    }

    fun getLoginState(): Flow<Boolean> {

        return context.dataStore.data.map {

            it[IS_LOGGED_IN] ?: false

        }

    }

    suspend fun clearSession() {

        context.dataStore.edit {

            it.clear()

        }

    }

}