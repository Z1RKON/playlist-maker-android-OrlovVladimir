package com.example.playlistmaker.data.database

import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine // <-- ВАЖНЫЙ ИМПОРТ
import kotlinx.coroutines.flow.map

class DatabaseMock {

    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    private val _tracks = MutableStateFlow<List<Track>>(emptyList())

    private val playlists: Flow<List<Playlist>> = _playlists.asStateFlow()
    private val tracks: Flow<List<Track>> = _tracks.asStateFlow()

    fun getAllPlaylists(): Flow<List<Playlist>> {
        return combine(playlists, tracks) { currentPlaylists, allTracks ->
            currentPlaylists.map { playlist ->
                val playlistTracks = allTracks.filter { track -> track.playlistId == playlist.id }
                playlist.copy(tracks = playlistTracks, tracksCount = playlistTracks.size)
            }
        }
    }

    fun addNewPlaylist(name: String, description: String) {
        val newPlaylist = Playlist(
            id = (_playlists.value.maxOfOrNull { it.id } ?: 0L) + 1,
            name = name,
            description = description,
            imagePath = null,
            tracks = emptyList(),
            tracksCount = 0
        )
        _playlists.value += newPlaylist
    }

    fun getFavoriteTracks(): Flow<List<Track>> {
        return tracks.map { allTracks -> allTracks.filter { it.isFavorite } }
    }

    fun isFavorite(trackId: Long): Boolean {
        return _tracks.value.find { it.trackId == trackId }?.isFavorite ?: false
    }
    fun deleteTrack(track: Track) {
        val currentTracks = _tracks.value.toMutableList()
        currentTracks.removeAll { it.trackId == track.trackId }
        _tracks.value = currentTracks
    }
    fun insertTrack(track: Track) {
        val currentTracks = _tracks.value.toMutableList()
        currentTracks.removeAll { it.trackId == track.trackId }
        currentTracks.add(track)
        _tracks.value = currentTracks
    }
}
