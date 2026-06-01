package com.example.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.creator.Creator
import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.interactor.SearchHistoryInteractor
import com.example.playlistmaker.domain.interactor.TracksInteractor
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

class SearchViewModel(
    private val tracksInteractor: TracksInteractor,
    private val searchHistoryInteractor: SearchHistoryInteractor
) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState  = _searchScreenState.asStateFlow()

    private var searchJob: Job? = null

    val history: StateFlow<List<Track>> = searchHistoryInteractor.getHistoryFlow()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    fun search(whatSearch: String) {
        if (whatSearch.isBlank()) {
            searchJob?.cancel()
            _searchScreenState.value = SearchState.Initial
            return
        }

        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            // Задержка (debounce) перед поиском, чтобы не спамить запросами при вводе
            delay(2000L)
            
            _searchScreenState.update { SearchState.Searching }
            try {
                tracksInteractor.searchTracks(expression = whatSearch)
                    .collect { foundTracks ->
                        _searchScreenState.update { SearchState.Success(list = foundTracks) }
                    }
            } catch (e: IOException) {
                _searchScreenState.update { SearchState.Fail(e.message.toString()) }
            }
        }
    }

    fun addTrackToHistory(track: Track) {
        viewModelScope.launch {
            searchHistoryInteractor.addTrackToHistory(track)
        }
    }
    fun clearHistory() {
        viewModelScope.launch {
            searchHistoryInteractor.clearHistory()
        }
    }
    fun clearResults() {
        searchJob?.cancel()
        _searchScreenState.value = SearchState.Initial
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return Creator.provideSearchViewModel() as T
                }
            }
    }
}
