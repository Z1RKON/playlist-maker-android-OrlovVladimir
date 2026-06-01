package com.example.playlistmaker.data.database

import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.domain.`interface`.PlaylistsRepository
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaylistsRepositoryImpl(
    private val appDatabase: AppDatabase,
    private val playlistDbMapper: PlaylistDbMapper,
    private val trackDbMapper: TrackDbMapper,
    private val gson: Gson
) : PlaylistsRepository {

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return appDatabase.playlistDao().getAllPlaylists().map { entities ->
            entities.map { playlistDbMapper.map(it) }
        }
    }

    override suspend fun addNewPlaylist(name: String, description: String, imagePath: String?) {
        val entity = PlaylistEntity(
            name = name,
            description = description,
            imagePath = imagePath,
            trackIdsJson = "[]",
            tracksCount = 0
        )
        appDatabase.playlistDao().insertPlaylist(entity)
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlist: Playlist) {
        val playlistEntity = appDatabase.playlistDao().getPlaylistById(playlist.id) ?: return
        val trackIds = playlistDbMapper.mapTrackIds(playlistEntity.trackIdsJson).toMutableList()
        
        if (!trackIds.contains(track.trackId)) {
            trackIds.add(track.trackId)
            val updatedPlaylist = playlistEntity.copy(
                trackIdsJson = gson.toJson(trackIds),
                tracksCount = trackIds.size
            )
            appDatabase.playlistDao().updatePlaylist(updatedPlaylist)
            appDatabase.trackDao().insertTrack(trackDbMapper.map(track))
        }
    }

    override suspend fun deleteTrackFromPlaylist(track: Track, playlist: Playlist) {
        val playlistEntity = appDatabase.playlistDao().getPlaylistById(playlist.id) ?: return
        val trackIds = playlistDbMapper.mapTrackIds(playlistEntity.trackIdsJson).toMutableList()
        
        if (trackIds.remove(track.trackId)) {
            val updatedPlaylist = playlistEntity.copy(
                trackIdsJson = gson.toJson(trackIds),
                tracksCount = trackIds.size
            )
            appDatabase.playlistDao().updatePlaylist(updatedPlaylist)
        }
    }

    override suspend fun getPlaylistById(id: Long): Playlist? {
        return appDatabase.playlistDao().getPlaylistById(id)?.let { 
            playlistDbMapper.map(it)
        }
    }

    override fun getTracksForPlaylist(trackIds: List<Long>): Flow<List<Track>> {
        return appDatabase.trackDao().getTracksByIds(trackIds).map { entities ->
            entities.map { trackDbMapper.map(it) }
        }
    }

    override suspend fun deletePlaylist(playlist: Playlist) {
        appDatabase.playlistDao().deletePlaylist(playlistDbMapper.map(playlist))
    }
}
