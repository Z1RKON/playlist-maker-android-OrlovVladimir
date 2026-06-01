package com.example.playlistmaker.ui.navigation

enum class Screen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    SETTINGS("settings"),
    PLAYLISTS("playlists"),
    NEW_PLAYLIST("new_playlist"),
    TRACK_DETAILS("track_details/{trackId}"),
    FAVORITES("favorites"),
    PLAYLIST_DETAILS("playlist_details/{playlistId}")
}

fun Screen.createRoute(id: Long): String {
    return when (this) {
        Screen.TRACK_DETAILS -> "track_details/$id"
        Screen.PLAYLIST_DETAILS -> "playlist_details/$id"
        else -> throw IllegalArgumentException("createRoute can only be called on screens with parameters")
    }
}
