package com.example.playlistmaker.domain.interactor

import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.`interface`.TracksRepository
import kotlinx.coroutines.flow.Flow

class TracksInteractor(private val repository: TracksRepository) {

    fun searchTracks(expression: String): Flow<List<Track>> {
        return repository.searchTracks(expression)
    }
    suspend fun getTrackById(trackId: Long): Track? {
        return repository.getTrackById(trackId)
    }
}
