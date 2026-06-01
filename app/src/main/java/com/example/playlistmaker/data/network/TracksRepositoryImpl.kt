package com.example.playlistmaker.data.network

import com.example.playlistmaker.data.dto.TrackDetailsRequest
import com.example.playlistmaker.data.dto.TracksSearchRequest
import com.example.playlistmaker.data.dto.TracksSearchResponse
import com.example.playlistmaker.domain.`interface`.NetworkClient
import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.`interface`.TracksRepository
import java.text.SimpleDateFormat
import java.util.Locale
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    private val timeFormatter = SimpleDateFormat("mm:ss", Locale.getDefault())
    override fun searchTracks(expression: String): Flow<List<Track>> = flow {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode == 200) {
            val tracks = (response as TracksSearchResponse).results.map { dto ->
                Track(
                    trackId = dto.trackId,
                    trackName = dto.trackName ?: "",
                    artistName = dto.artistName ?: "",
                    trackTime = timeFormatter.format(dto.trackTime ?: 0L),
                    image = dto.image ?: "",
                    isFavorite = dto.isFavorite,
                    playlistId = dto.playlistId
                )
            }
            emit(tracks)
        } else {
            emit(emptyList())
        }
    }
    override suspend fun getTrackById(trackId: Long): Track? {
        val response = networkClient.doRequest(TrackDetailsRequest(trackId))
        if (response.resultCode == 200) {
            val dto = (response as TracksSearchResponse).results.firstOrNull()
            return dto?.let {
                Track(
                    trackId = it.trackId,
                    trackName = it.trackName ?: "",
                    artistName = it.artistName ?: "",
                    trackTime = timeFormatter.format(it.trackTime ?: 0L),
                    image = it.image ?: "",
                    isFavorite = it.isFavorite,
                    playlistId = it.playlistId
                )
            }
        }
        return null
    }
}
