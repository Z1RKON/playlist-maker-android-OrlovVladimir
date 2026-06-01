package com.example.playlistmaker.domain.`interface`

import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow

interface PlaylistsRepository {
    fun getAllPlaylists(): Flow<List<Playlist>>
    suspend fun addNewPlaylist(name: String, description: String, imagePath: String?)
    suspend fun insertTrackToPlaylist(track: Track, playlist: Playlist)
    suspend fun deleteTrackFromPlaylist(track: Track, playlist: Playlist)
    suspend fun getPlaylistById(id: Long): Playlist?
    fun getTracksForPlaylist(trackIds: List<Long>): Flow<List<Track>>
    suspend fun deletePlaylist(playlist: Playlist)
}
