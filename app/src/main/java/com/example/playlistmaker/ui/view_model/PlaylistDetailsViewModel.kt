package com.example.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.creator.Creator
import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.interactor.PlaylistsInteractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlaylistDetailsViewModel(
    private val playlistId: Long,
    private val playlistsInteractor: PlaylistsInteractor
) : ViewModel() {

    private val _playlistState = MutableStateFlow<Playlist?>(null)
    val playlistState: StateFlow<Playlist?> = _playlistState.asStateFlow()

    private val _tracksState = MutableStateFlow<List<Track>>(emptyList())
    val tracksState: StateFlow<List<Track>> = _tracksState.asStateFlow()

    init {
        loadPlaylist()
    }

    private fun loadPlaylist() {
        viewModelScope.launch {
            val playlist = playlistsInteractor.getPlaylistById(playlistId)
            _playlistState.value = playlist
            if (playlist != null) {
                playlistsInteractor.getTracksForPlaylist(playlist.trackIds).collect { tracks ->
                    _tracksState.value = tracks
                }
            }
        }
    }

    fun deleteTrack(track: Track) {
        viewModelScope.launch {
            val currentPlaylist = _playlistState.value ?: return@launch
            playlistsInteractor.deleteTrackFromPlaylist(track, currentPlaylist)
            loadPlaylist()
        }
    }

    fun deletePlaylist() {
        viewModelScope.launch {
            val currentPlaylist = _playlistState.value ?: return@launch
            playlistsInteractor.deletePlaylist(currentPlaylist)
        }
    }

    companion object {
        fun getViewModelFactory(playlistId: Long): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return PlaylistDetailsViewModel(
                        playlistId = playlistId,
                        playlistsInteractor = Creator.getPlaylistsInteractor()
                    ) as T
                }
            }
    }
}
