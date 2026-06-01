package com.example.playlistmaker.ui.screen


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.playlistmaker.R
import com.example.playlistmaker.creator.Creator
import com.example.playlistmaker.ui.component.ContentScreen
import com.example.playlistmaker.ui.component.Header
import com.example.playlistmaker.ui.view_model.FavoritesViewModel

@Composable
fun FavoritesScreen(
    onBackPressed: () -> Unit,
    onTrackClick: (Long) -> Unit,
    viewModel: FavoritesViewModel = viewModel(factory = Creator.provideFavoritesViewModelFactory())
) {
    val favoriteTracks by viewModel.favoriteTracks.collectAsState()

    Scaffold(
        topBar = {
            Header(onBackPressed = onBackPressed, title = stringResource(id = R.string.favorite))
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ContentScreen(
                tracks = favoriteTracks,
                onTrackClick = onTrackClick,
                onLongClick = { track ->
                    viewModel.removeFromFavorites(track)
                },
                emptyScreenDescription = stringResource(R.string.favorite_list_is_empty)
            )
        }
    }
}
