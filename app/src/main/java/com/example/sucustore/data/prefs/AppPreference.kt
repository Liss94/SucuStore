package com.example.sucustore.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("sucustore_prefs")

object AppPreferences {
    private val KEY_SEEDED = booleanPreferencesKey("seed_done")
    private val KEY_LOGGED_EMAIL = stringPreferencesKey("logged_email")

    fun seededFlow(context: Context): Flow<Boolean> =
        context.dataStore.data.map { it[KEY_SEEDED] ?: false }

    suspend fun setSeeded(context: Context, value: Boolean) {
        context.dataStore.edit { it[KEY_SEEDED] = value }
    }

    fun loggedEmailFlow(context: Context): Flow<String?> =
        context.dataStore.data.map { it[KEY_LOGGED_EMAIL] }

    suspend fun setLoggedEmail(context: Context, email: String?) {
        context.dataStore.edit { prefs ->
            if (email == null) prefs.remove(KEY_LOGGED_EMAIL) else prefs[KEY_LOGGED_EMAIL] = email
        }
    }
}