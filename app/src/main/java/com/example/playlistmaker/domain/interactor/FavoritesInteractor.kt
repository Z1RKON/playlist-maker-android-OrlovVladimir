package com.example.playlistmaker.domain.interactor

import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.`interface`.FavoritesRepository
import kotlinx.coroutines.flow.Flow

class FavoritesInteractor(private val favoritesRepository: FavoritesRepository) {

    fun getFavoriteTracks(): Flow<List<Track>> {
        return favoritesRepository.getFavoriteTracks()
    }

    suspend fun toggleFavorite(track: Track) {
        if (favoritesRepository.isFavorite(track.trackId)) {
            favoritesRepository.removeFromFavorites(track)
        } else {
            favoritesRepository.addToFavorites(track)
        }
    }
    suspend fun isFavorite(trackId: Long): Boolean {
        return favoritesRepository.isFavorite(trackId)
    }
    
    suspend fun removeFromFavorites(track: Track) {
        favoritesRepository.removeFromFavorites(track)
    }
}
