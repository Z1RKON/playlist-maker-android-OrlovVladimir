package com.example.playlistmaker.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.playlistmaker.R
import com.example.playlistmaker.creator.Creator
import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.ui.component.Header
import com.example.playlistmaker.ui.component.PlaylistListItem
import com.example.playlistmaker.ui.view_model.PlaylistsViewModel

@Composable
fun PlaylistsScreen(
    onBackPressed: () -> Unit,
    onAddNewPlaylist: () -> Unit,
    onPlaylistClick: (Playlist) -> Unit,
    viewModel: PlaylistsViewModel = viewModel(factory = Creator.providePlaylistsViewModelFactory())
) {
    val playlists by viewModel.playlists.collectAsState()

    Scaffold(
        topBar = {
            Header(
                title = stringResource(id = R.string.playlists),
                onBackPressed = onBackPressed
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddNewPlaylist,
                modifier = Modifier.padding(17.dp),
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.onBackground,
                contentColor = MaterialTheme.colorScheme.background
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = stringResource(R.string.add_playlist)
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (playlists.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(id = R.string.no_playlists_yet),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(top = 16.dp)
                ) {
                    items(
                        items = playlists,
                        key = { playlist -> playlist.id }
                    ) { playlist ->
                        PlaylistListItem(
                            playlist = playlist,
                            onClick = onPlaylistClick
                        )
                    }
                }
            }
        }
    }
}
