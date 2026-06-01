package com.example.playlistmaker.domain.interactor

import com.example.playlistmaker.domain.`interface`.SearchHistoryRepository
import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow

class SearchHistoryInteractor(private val repository: SearchHistoryRepository) {
    fun getHistoryFlow(): Flow<List<Track>> {
        return repository.getHistoryFlow()
    }

    suspend fun addTrackToHistory(track: Track) {
        repository.addTrackToHistory(track)
    }

    suspend fun clearHistory() {
        repository.clearHistory()
    }
}
