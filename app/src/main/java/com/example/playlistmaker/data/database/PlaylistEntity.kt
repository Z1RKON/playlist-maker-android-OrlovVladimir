package com.example.playlistmaker.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "playlist_table")
data class PlaylistEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val imagePath: String?,
    val trackIdsJson: String, // Храним список ID треков как JSON строку
    val tracksCount: Int
)
