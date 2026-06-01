package com.example.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.creator.Creator
import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.interactor.FavoritesInteractor
import com.example.playlistmaker.domain.interactor.PlaylistsInteractor
import com.example.playlistmaker.domain.interactor.TracksInteractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TrackDetailsViewModel(
    private val trackId: Long,
    private val tracksInteractor: TracksInteractor,
    private val playlistsInteractor: PlaylistsInteractor,
    private val favoritesInteractor: FavoritesInteractor
) : ViewModel() {

    private val _trackState = MutableStateFlow<Track?>(null)
    val trackState = _trackState.asStateFlow()

    val playlists: StateFlow<List<Playlist>> = playlistsInteractor.getAllPlaylists()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    init {
        viewModelScope.launch {
            var track = tracksInteractor.getTrackById(trackId)
            if (track != null) {
                val isFavorite =
                    favoritesInteractor.isFavorite(track.trackId)

                if (isFavorite) {
                    track = track.copy(isFavorite = true)
                }
            }
            _trackState.value = track
        }
    }

    fun toggleFavorite() {
        _trackState.value?.let { currentTrack ->
            viewModelScope.launch {
                favoritesInteractor.toggleFavorite(currentTrack)
                _trackState.value = currentTrack.copy(isFavorite = !currentTrack.isFavorite)
            }
        }
    }

    fun addTrackToPlaylist(playlist: Playlist) {
        _trackState.value?.let { currentTrack ->
            viewModelScope.launch {
                playlistsInteractor.insertTrackToPlaylist(currentTrack, playlist)
            }
        }
    }

    companion object {
        fun getViewModelFactory(trackId: Long): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TrackDetailsViewModel(
                        trackId = trackId,
                        tracksInteractor = Creator.getTracksInteractor(),
                        playlistsInteractor = Creator.getPlaylistsInteractor(),
                        favoritesInteractor = Creator.getFavoritesInteractor()
                    ) as T
                }
            }
    }
}
