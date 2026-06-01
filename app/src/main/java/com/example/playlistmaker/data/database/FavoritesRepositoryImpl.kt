package com.example.playlistmaker.data.database

import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.`interface`.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritesRepositoryImpl(
    private val appDatabase: AppDatabase,
    private val trackDbMapper: TrackDbMapper
) : FavoritesRepository {

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return appDatabase.trackDao().getFavoriteTracks().map { entities ->
            entities.map { trackDbMapper.map(it) }
        }
    }

    override suspend fun isFavorite(trackId: Long): Boolean {
        return appDatabase.trackDao().getTrackById(trackId)?.isFavorite ?: false
    }

    override suspend fun addToFavorites(track: Track) {
        appDatabase.trackDao().insertTrack(trackDbMapper.map(track.copy(isFavorite = true)))
    }

    override suspend fun removeFromFavorites(track: Track) {
        val entity = appDatabase.trackDao().getTrackById(track.trackId)
        if (entity != null) {
            appDatabase.trackDao().deleteTrack(entity)
        }
    }
}
