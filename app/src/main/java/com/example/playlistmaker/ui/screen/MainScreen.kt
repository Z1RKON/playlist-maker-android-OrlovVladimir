package com.example.playlistmaker.ui.screen


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R
import com.example.playlistmaker.ui.component.MenuItem
import com.example.playlistmaker.ui.theme.YsDisplay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onSearchClick: () -> Unit = {},
    onPlaylistsClick: () -> Unit = {},
    onFavoritesClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Playlist maker",
                        fontSize = 22.sp,
                        fontFamily = YsDisplay,
                        fontWeight = FontWeight.Medium,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                )
            )
        }
    ) { paddingValues ->
        Column (
            modifier = Modifier
                .padding(paddingValues)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                )
        ) {

            Column(
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colorScheme.background,
                        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                    )
            ) {
                MenuItem(
                    text = stringResource(R.string.search),
                    iconPainter = painterResource(id = R.drawable.ic_search),
                    onClick = onSearchClick
                )
                MenuItem(
                    text = stringResource(R.string.playlist),
                    iconPainter = painterResource(id = R.drawable.ic_library),
                    onClick = onPlaylistsClick
                )
                MenuItem(
                    text = stringResource(R.string.favorite),
                    iconPainter = painterResource(id = R.drawable.ic_favorite),
                    onClick = onFavoritesClick
                )
                MenuItem(
                    text = stringResource(R.string.settings),
                    iconPainter = painterResource(id = R.drawable.ic_settings),
                    onClick = onSettingsClick
                )
            }
        }
    }
}