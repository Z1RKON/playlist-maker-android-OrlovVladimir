package com.example.playlistmaker.data

import com.example.playlistmaker.data.dto.TrackDto
import com.example.playlistmaker.data.storage.SearchHistoryStorage
import com.example.playlistmaker.domain.`interface`.SearchHistoryRepository
import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class SearchHistoryRepositoryImpl(
    private val storage: SearchHistoryStorage
) : SearchHistoryRepository {

    private companion object {
        const val MAX_HISTORY_SIZE = 10
    }

    override fun getHistoryFlow(): Flow<List<Track>> {
        return storage.getHistory().map { list ->
            list.map { dto ->
                Track(
                    trackId = dto.trackId,
                    trackName = dto.trackName ?: "",
                    artistName = dto.artistName ?: "",
                    trackTime = "", // В истории время может быть не критично или нужно конвертировать
                    image = dto.image ?: "",
                    isFavorite = dto.isFavorite,
                    playlistId = dto.playlistId
                )
            }
        }
    }

    override suspend fun addTrackToHistory(track: Track) {
        val currentHistory = storage.getHistory().first().toMutableList()
        currentHistory.removeAll { it.trackId == track.trackId }
        
        currentHistory.add(0, mapToDto(track))
        
        if (currentHistory.size > MAX_HISTORY_SIZE) {
            currentHistory.removeAt(currentHistory.size - 1)
        }
        
        storage.saveHistory(currentHistory)
    }

    override suspend fun clearHistory() {
        storage.clearHistory()
    }

    private fun mapToDto(track: Track): TrackDto {
        return TrackDto(
            trackId = track.trackId,
            trackName = track.trackName,
            artistName = track.artistName,
            trackTime = 0L, // Нужно ли тут реальное время?
            image = track.image,
            isFavorite = track.isFavorite,
            playlistId = track.playlistId
        )
    }
}
