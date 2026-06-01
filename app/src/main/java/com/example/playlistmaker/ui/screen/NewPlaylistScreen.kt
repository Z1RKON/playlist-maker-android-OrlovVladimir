package com.example.playlistmaker.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.playlistmaker.R
import com.example.playlistmaker.creator.Creator
import com.example.playlistmaker.ui.component.Header
import com.example.playlistmaker.ui.component.PrimaryButton
import com.example.playlistmaker.ui.component.StyledTextField
import com.example.playlistmaker.ui.view_model.PlaylistsViewModel

@Composable
fun NewPlaylistScreen(
    onBackPressed: () -> Unit,
    viewModel: PlaylistsViewModel = viewModel(factory = Creator.providePlaylistsViewModelFactory())
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    val isButtonEnabled = name.isNotBlank()

    Scaffold(
        topBar = {
            Header(
                title = stringResource(id = R.string.new_playlist),
                onBackPressed = onBackPressed
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .padding(vertical = 132.dp)
                    .padding(bottom = 20.dp)
                    .size(120.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable {
                        launcher.launch("image/*")
                    },
                contentAlignment = Alignment.Center
            ) {
                if (imageUri != null) {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_add_photo),
                        contentDescription = stringResource(R.string.add_playlist_cover),
                        tint = MaterialTheme.colorScheme.surface
                    )
                }
            }

            StyledTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = stringResource(id = R.string.playlist_name_placeholder)
            )

            Spacer(modifier = Modifier.height(16.dp))

            StyledTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = stringResource(id = R.string.playlist_description_placeholder)
            )

            Spacer(modifier = Modifier.weight(1f))

            PrimaryButton(
                text = stringResource(id = R.string.create_button),
                onClick = {
                    if (isButtonEnabled) {
                        viewModel.createNewPlaylist(name, description, imageUri?.toString())
                        onBackPressed()
                    }
                },
                enabled = isButtonEnabled,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}
