package com.example.playlistmaker.domain.entity

data class Playlist(
    val id: Long = 0,
    val name: String,
    val description: String,
    val imagePath: String?,
    var tracks: List<Track>,
    val tracksCount: Int,
    val trackIds: List<Long> = emptyList()
)
