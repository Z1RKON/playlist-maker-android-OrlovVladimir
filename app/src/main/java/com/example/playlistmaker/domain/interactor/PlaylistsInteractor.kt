package com.example.playlistmaker.domain.interactor

import com.example.playlistmaker.domain.`interface`.PlaylistsRepository
import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.domain.entity.Track
import kotlinx.coroutines.flow.Flow

class PlaylistsInteractor(private val playlistsRepository: PlaylistsRepository) {

    fun getAllPlaylists(): Flow<List<Playlist>> {
        return playlistsRepository.getAllPlaylists()
    }

    suspend fun addNewPlaylist(name: String, description: String, imagePath: String?) {
        playlistsRepository.addNewPlaylist(name, description, imagePath)
    }
    suspend fun insertTrackToPlaylist(track: Track, playlist: Playlist) {
        playlistsRepository.insertTrackToPlaylist(track, playlist)
    }

    suspend fun deleteTrackFromPlaylist(track: Track, playlist: Playlist) {
        playlistsRepository.deleteTrackFromPlaylist(track, playlist)
    }
    
    suspend fun getPlaylistById(id: Long): Playlist? {
        return playlistsRepository.getPlaylistById(id)
    }
    
    fun getTracksForPlaylist(trackIds: List<Long>): Flow<List<Track>> {
        return playlistsRepository.getTracksForPlaylist(trackIds)
    }

    suspend fun deletePlaylist(playlist: Playlist) {
        playlistsRepository.deletePlaylist(playlist)
    }
}
