package com.example.playlistmaker.data.storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.playlistmaker.data.dto.TrackDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "search_history")

class SearchHistoryStorage(private val context: Context, private val gson: Gson) {

    private val HISTORY_KEY = stringPreferencesKey("history_list")

    fun getHistory(): Flow<List<TrackDto>> {
        return context.dataStore.data.map { preferences ->
            val json = preferences[HISTORY_KEY] ?: "[]"
            val type = object : TypeToken<List<TrackDto>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        }
    }

    suspend fun saveHistory(history: List<TrackDto>) {
        val json = gson.toJson(history)
        context.dataStore.edit { preferences ->
            preferences[HISTORY_KEY] = json
        }
    }

    suspend fun clearHistory() {
        context.dataStore.edit { preferences ->
            preferences.remove(HISTORY_KEY)
        }
    }
}
