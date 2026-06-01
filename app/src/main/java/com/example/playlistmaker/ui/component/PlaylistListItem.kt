package com.example.playlistmaker.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.playlistmaker.R
import com.example.playlistmaker.domain.entity.Playlist
import com.example.playlistmaker.ui.theme.YsDisplay
import androidx.compose.ui.text.font.FontWeight

@Composable
fun PlaylistListItem(
    playlist: Playlist,
    onClick: (Playlist) -> Unit
) {
    Row(
        modifier = Modifier
            .clickable { onClick(playlist) }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (playlist.imagePath != null) {
            AsyncImage(
                model = playlist.imagePath,
                contentDescription = playlist.name,
                modifier = Modifier
                    .size(45.dp)
                    .clip(RoundedCornerShape(2.dp)),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(id = R.drawable.ic_add_photo),
                error = painterResource(id = R.drawable.ic_add_photo)
            )
        } else {
            Icon(
                modifier = Modifier.size(45.dp),
                painter = painterResource(id = R.drawable.ic_add_photo),
                contentDescription = playlist.name,
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        Column(
            modifier = Modifier
                .padding(start = 8.dp)
                .weight(1f)
        ) {
            Text(
                text = playlist.name,
                fontFamily = YsDisplay,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
            val count = playlist.tracksCount
            val trackCountText = "$count ${getTrackWord(count)}"
            Text(
                text = trackCountText,
                fontFamily = YsDisplay,
                fontWeight = FontWeight.Normal,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

fun getTrackWord(count: Int): String {
    return when {
        count % 10 == 1 && count % 100 != 11 -> "трек"
        count % 10 in 2..4 && count % 100 !in 12..14 -> "трека"
        else -> "треков"
    }
}
