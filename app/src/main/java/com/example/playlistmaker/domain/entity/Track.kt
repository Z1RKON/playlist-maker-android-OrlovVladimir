package com.example.playlistmaker.domain.entity

data class Track(
    val trackId: Long,
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    val image: String,
    var isFavorite: Boolean = false,
    var playlistId: Long = 0
)