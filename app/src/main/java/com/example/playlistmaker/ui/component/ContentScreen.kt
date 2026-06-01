package com.example.playlistmaker.ui.component

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.playlistmaker.domain.entity.Track

@Composable
fun ContentScreen(
    tracks: List<Track>,
    onTrackClick: (Long) -> Unit,
    onLongClick: (Track) -> Unit = {},
    emptyScreenDescription: String,
    showEmptyScreen: Boolean = true
) {
    if (tracks.isEmpty() && showEmptyScreen) {
        Error(description = emptyScreenDescription)
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(
                items = tracks,
                key = { track -> track.trackId }
            ) { track ->
                TrackListItem(
                    track = track,
                    onClick = { onTrackClick(track.trackId) },
                    onLongClick = { onLongClick(track) }
                )
            }
        }
    }
}
