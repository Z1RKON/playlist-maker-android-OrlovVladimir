package com.example.playlistmaker.creator

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.playlistmaker.data.SearchHistoryRepositoryImpl
import com.example.playlistmaker.data.database.AppDatabase
import com.example.playlistmaker.data.database.FavoritesRepositoryImpl
import com.example.playlistmaker.data.database.PlaylistDbMapper
import com.example.playlistmaker.data.database.PlaylistsRepositoryImpl
import com.example.playlistmaker.data.database.TrackDbMapper
import com.example.playlistmaker.data.network.RetrofitNetworkClient
import com.example.playlistmaker.data.network.TracksRepositoryImpl
import com.example.playlistmaker.data.storage.SearchHistoryStorage
import com.example.playlistmaker.domain.interactor.FavoritesInteractor
import com.example.playlistmaker.domain.interactor.PlaylistsInteractor
import com.example.playlistmaker.domain.`interface`.SearchHistoryRepository
import com.example.playlistmaker.domain.`interface`.TracksRepository
import com.example.playlistmaker.domain.interactor.SearchHistoryInteractor
import com.example.playlistmaker.domain.interactor.TracksInteractor
import com.example.playlistmaker.domain.`interface`.FavoritesRepository
import com.example.playlistmaker.domain.`interface`.PlaylistsRepository
import com.example.playlistmaker.ui.view_model.FavoritesViewModel
import com.example.playlistmaker.ui.view_model.PlaylistsViewModel
import com.example.playlistmaker.ui.view_model.SearchViewModel
import com.example.playlistmaker.ui.view_model.TrackDetailsViewModel
import com.google.gson.Gson

object Creator {

    private lateinit var applicationContext: Context
    private val gson by lazy { Gson() }
    
    private val database: AppDatabase by lazy {
        Room.databaseBuilder(applicationContext, AppDatabase::class.java, "database.db")
            .build()
    }

    fun init(context: Context) {
        applicationContext = context.applicationContext
    }

    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(networkClient = RetrofitNetworkClient())
    }

    fun getPlaylistsRepository(): PlaylistsRepository {
        return PlaylistsRepositoryImpl(
            appDatabase = database,
            playlistDbMapper = PlaylistDbMapper(gson),
            trackDbMapper = TrackDbMapper(),
            gson = gson
        )
    }

    private fun getSearchHistoryRepository(): SearchHistoryRepository {
        return SearchHistoryRepositoryImpl(
            storage = SearchHistoryStorage(applicationContext, gson)
        )
    }

    fun getFavoritesRepository(): FavoritesRepository {
        return FavoritesRepositoryImpl(
            appDatabase = database,
            trackDbMapper = TrackDbMapper()
        )
    }

    fun getTracksInteractor(): TracksInteractor {
        return TracksInteractor(getTracksRepository())
    }

    fun getSearchHistoryInteractor(): SearchHistoryInteractor {
        return SearchHistoryInteractor(getSearchHistoryRepository())
    }

    fun getPlaylistsInteractor(): PlaylistsInteractor {
        return PlaylistsInteractor(getPlaylistsRepository())
    }

    fun getFavoritesInteractor(): FavoritesInteractor {
        return FavoritesInteractor(getFavoritesRepository())
    }

    fun provideSearchViewModel(): SearchViewModel {
        return SearchViewModel(
            tracksInteractor = getTracksInteractor(),
            searchHistoryInteractor = getSearchHistoryInteractor()
        )
    }

    fun providePlaylistsViewModel(): PlaylistsViewModel {
        return PlaylistsViewModel(
            getPlaylistsInteractor(),
            getFavoritesInteractor()
        )
    }

    fun providePlaylistsViewModelFactory(): ViewModelProvider.Factory =
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return providePlaylistsViewModel() as T
            }
        }

    fun provideFavoritesViewModel(): FavoritesViewModel {
        return FavoritesViewModel(
            favoritesInteractor = getFavoritesInteractor()
        )
    }

    fun provideFavoritesViewModelFactory(): ViewModelProvider.Factory =
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return provideFavoritesViewModel() as T
            }
        }
        
    fun provideTrackDetailsViewModel(trackId: Long): TrackDetailsViewModel {
        return TrackDetailsViewModel(
            trackId = trackId,
            tracksInteractor = getTracksInteractor(),
            playlistsInteractor = getPlaylistsInteractor(),
            favoritesInteractor = getFavoritesInteractor()
        )
    }
}
