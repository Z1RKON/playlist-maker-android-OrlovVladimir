package com.example.playlistmaker.ui.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
//import coil.compose.rememberAsyncImagePainter
import com.example.playlistmaker.R
import com.example.playlistmaker.ui.component.Header
import com.example.playlistmaker.ui.component.PlaylistListItem
import com.example.playlistmaker.ui.theme.YsDisplay
import com.example.playlistmaker.ui.view_model.TrackDetailsViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackDetailsScreen(
    trackId: Long,
    onBackPressed: () -> Unit,
    viewModel: TrackDetailsViewModel = viewModel(factory = TrackDetailsViewModel.getViewModelFactory(trackId))
) {
    val track by viewModel.trackState.collectAsState()
    val playlists by viewModel.playlists.collectAsState()

    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showBottomSheet by remember { mutableStateOf(false) }
    val context = LocalContext.current

    if (track == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        val currentTrack = track!!
        Scaffold(
            topBar = { Header(title = "", onBackPressed = onBackPressed) }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .padding(top = 30.dp)
            ) {
                val iconRes = R.drawable.ic_yesterday
//                val iconRes = R.drawable.ic_add_photo
                AsyncImage(
                    modifier = Modifier
                        .size(312.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(8.dp)),
                    model = currentTrack.image,
                    contentDescription = currentTrack.trackName,
                    placeholder = painterResource(iconRes),
                    error = painterResource(iconRes)
                )

                Text(
                    text = currentTrack.trackName,
                    fontFamily = YsDisplay,
                    fontWeight = FontWeight.Medium,
                    fontSize = 22.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 24.dp, bottom = 12.dp)
                )
                Text(
                    text = currentTrack.artistName,
                    fontFamily = YsDisplay,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                )

                Spacer(modifier = Modifier.height(54.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { showBottomSheet = true },
                        modifier = Modifier
                            .size(51.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = stringResource(R.string.add_to_playlist),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    IconButton(
                        onClick = { viewModel.toggleFavorite() },
                        modifier = Modifier
                            .size(51.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                    ) {
                        Icon(
                            imageVector = if (currentTrack.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = stringResource(R.string.add_to_favorites),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        stringResource(id = R.string.duration),
                        fontFamily = YsDisplay,
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    Text(
                        currentTrack.trackTime,
                        fontFamily = YsDisplay,
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 832.dp)
                        .padding(horizontal = 12.dp)
                ) {
                    Text(
                        text = stringResource(R.string.add_to_playlist),
                        fontFamily = YsDisplay,
                        fontWeight = FontWeight.Medium,
                        fontSize = 19.sp,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                    )

                    LazyColumn(
                        modifier = Modifier.padding(bottom = 32.dp)
                    ) {
                        items(playlists) { playlist ->
                            PlaylistListItem(
                                playlist = playlist,
                                onClick = { selectedPlaylist ->
                                    scope.launch {
                                        sheetState.hide()
                                    }.invokeOnCompletion {
                                        if (!sheetState.isVisible) {
                                            showBottomSheet = false
                                            viewModel.addTrackToPlaylist(selectedPlaylist)
                                            val message = "Добавлено в плейлист ${selectedPlaylist.name}"
                                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                        }
                                    }

                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
