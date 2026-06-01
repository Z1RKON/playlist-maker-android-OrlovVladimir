package com.example.playlistmaker.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "track_table")
data class TrackEntity(
    @PrimaryKey
    val trackId: Long,
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    val image: String,
    val isFavorite: Boolean,
    val playlistId: Long,
    val addedAt: Long = System.currentTimeMillis()
)
