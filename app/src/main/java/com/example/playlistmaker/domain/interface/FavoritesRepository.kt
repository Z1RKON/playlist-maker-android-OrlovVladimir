package com.example.playlistmaker.domain.`interface`

import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun getFavoriteTracks(): Flow<List<Track>>
    suspend fun isFavorite(trackId: Long): Boolean
    suspend fun addToFavorites(track: Track)
    suspend fun removeFromFavorites(track: Track)
}
