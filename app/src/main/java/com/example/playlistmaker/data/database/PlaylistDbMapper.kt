package com.example.playlistmaker.data.database

import com.example.playlistmaker.domain.entity.Playlist
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class PlaylistDbMapper(private val gson: Gson) {

    fun map(playlist: Playlist): PlaylistEntity {
        return PlaylistEntity(
            id = playlist.id,
            name = playlist.name,
            description = playlist.description,
            imagePath = playlist.imagePath,
            trackIdsJson = gson.toJson(playlist.trackIds),
            tracksCount = playlist.tracksCount
        )
    }

    fun map(entity: PlaylistEntity): Playlist {
        val trackIds = mapTrackIds(entity.trackIdsJson)
        return Playlist(
            id = entity.id,
            name = entity.name,
            description = entity.description,
            imagePath = entity.imagePath,
            tracks = emptyList(),
            tracksCount = entity.tracksCount,
            trackIds = trackIds
        )
    }
    
    fun mapTrackIds(json: String): List<Long> {
        val type = object : TypeToken<List<Long>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }
}
