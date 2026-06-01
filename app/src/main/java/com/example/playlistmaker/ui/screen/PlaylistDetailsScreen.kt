package com.example.playlistmaker.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.playlistmaker.ui.component.Header
import com.example.playlistmaker.ui.component.TrackListItem
import com.example.playlistmaker.ui.view_model.PlaylistDetailsViewModel
import com.example.playlistmaker.domain.entity.Track

@Composable
fun PlaylistDetailsScreen(
    playlistId: Long,
    onBackPressed: () -> Unit,
    onTrackClick: (Long) -> Unit,
    viewModel: PlaylistDetailsViewModel = viewModel(factory = PlaylistDetailsViewModel.getViewModelFactory(playlistId))
) {
    val playlist by viewModel.playlistState.collectAsState()
    val tracks by viewModel.tracksState.collectAsState()
    
    var showDeletePlaylistDialog by remember { mutableStateOf(false) }
    var trackToDelete by remember { mutableStateOf<Track?>(null) }
    var showMenu by remember { mutableStateOf(false) }

    if (showDeletePlaylistDialog) {
        AlertDialog(
            onDismissRequest = { showDeletePlaylistDialog = false },
            title = { Text("Удалить плейлист?") },
            text = { Text("Вы хотите удалить плейлист «${playlist?.name}»?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deletePlaylist()
                    showDeletePlaylistDialog = false
                    onBackPressed()
                }) { Text("Да") }
            },
            dismissButton = {
                TextButton(onClick = { showDeletePlaylistDialog = false }) { Text("Нет") }
            }
        )
    }

    if (trackToDelete != null) {
        AlertDialog(
            onDismissRequest = { trackToDelete = null },
            title = { Text("Удалить трек?") },
            text = { Text("Вы хотите удалить трек из плейлиста?") },
            confirmButton = {
                TextButton(onClick = {
                    trackToDelete?.let { viewModel.deleteTrack(it) }
                    trackToDelete = null
                }) { Text("Да") }
            },
            dismissButton = {
                TextButton(onClick = { trackToDelete = null }) { Text("Нет") }
            }
        )
    }

    Scaffold(
        topBar = {
            Box(modifier = Modifier.fillMaxWidth()) {
                Header(
                    title = playlist?.name ?: "",
                    onBackPressed = onBackPressed
                )
                IconButton(
                    onClick = { showMenu = true },
                    modifier = Modifier.align(Alignment.CenterEnd).padding(end = 8.dp)
                ) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Меню")
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Удалить плейлист") },
                            onClick = {
                                showMenu = false
                                showDeletePlaylistDialog = true
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        if (playlist == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = playlist?.description ?: "",
                    fontSize = 14.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                
                Text(
                    text = "${playlist?.tracksCount} треков",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                LazyColumn {
                    items(tracks) { track ->
                        TrackListItem(
                            track = track,
                            onClick = { onTrackClick(track.trackId) },
                            onLongClick = { trackToDelete = track }
                        )
                    }
                }
            }
        }
    }
}
