package com.example.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.interactor.FavoritesInteractor
import com.example.playlistmaker.domain.interactor.PlaylistsInteractor
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PlaylistsViewModel(
    private val playlistsInteractor: PlaylistsInteractor,
    private val favoritesInteractor: FavoritesInteractor
) : ViewModel() {

    val playlists: StateFlow<List<Playlist>> = playlistsInteractor.getAllPlaylists()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    fun createNewPlaylist(name: String, description: String, imagePath: String?) {
        viewModelScope.launch {
            playlistsInteractor.addNewPlaylist(name, description, imagePath)
        }
    }

    fun addTrackToPlaylist(track: Track, playlist: Playlist) {
        viewModelScope.launch {
            playlistsInteractor.insertTrackToPlaylist(track, playlist)
        }
    }

    val favoriteTracks: StateFlow<List<Track>> = favoritesInteractor.getFavoriteTracks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    fun toggleFavorite(track: Track) {
        viewModelScope.launch {
            favoritesInteractor.toggleFavorite(track)
        }
    }
}
