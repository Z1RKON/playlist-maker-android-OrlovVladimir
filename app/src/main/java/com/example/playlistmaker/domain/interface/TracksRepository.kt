package com.example.playlistmaker.domain.`interface`

import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow

interface TracksRepository {
    fun searchTracks(expression: String): Flow<List<Track>>
    suspend fun getTrackById(trackId: Long): Track?
}