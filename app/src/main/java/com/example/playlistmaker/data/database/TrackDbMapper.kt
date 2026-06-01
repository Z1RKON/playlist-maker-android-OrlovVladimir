package com.example.playlistmaker.data.database

import com.example.playlistmaker.domain.entity.Track

class TrackDbMapper {

    fun map(track: Track): TrackEntity {
        return TrackEntity(
            trackId = track.trackId,
            trackName = track.trackName,
            artistName = track.artistName,
            trackTime = track.trackTime,
            image = track.image,
            isFavorite = track.isFavorite,
            playlistId = track.playlistId
        )
    }

    fun map(track: TrackEntity): Track {
        return Track(
            trackId = track.trackId,
            trackName = track.trackName,
            artistName = track.artistName,
            trackTime = track.trackTime,
            image = track.image,
            isFavorite = track.isFavorite,
            playlistId = track.playlistId
        )
    }
}
