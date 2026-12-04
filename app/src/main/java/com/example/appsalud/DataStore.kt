package com.example.appsalud

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "storeBoarding")

class StoreBoarding(private val context: Context)
{
    companion object
    {
        val STORE_BOARD = booleanPreferencesKey("store_board")
    }

    val getBoarding: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[STORE_BOARD] ?: false
        }

    suspend fun saveBoarding(value: Boolean)
    {
        context.dataStore.edit { preferences ->
            preferences[STORE_BOARD] = value
        }
    }
}