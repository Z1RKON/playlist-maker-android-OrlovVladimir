package com.example.playlistmaker.domain.`interface`

import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow

interface SearchHistoryRepository {
    fun getHistoryFlow(): Flow<List<Track>>
    suspend fun addTrackToHistory(track: Track)
    suspend fun clearHistory()
}
