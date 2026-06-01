package com.example.playlistmaker.ui.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.playlistmaker.domain.entity.Track
import com.example.playlistmaker.R
import com.example.playlistmaker.creator.App
import com.example.playlistmaker.ui.theme.YsDisplay

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TrackListItem(
    track: Track,
    onClick: () -> Unit,
    onLongClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            )
            .padding(horizontal = 16.dp), // Паддинг теперь внутри кликабельной области
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        val iconRes = if (App.getCurrentTheme()) {
            R.drawable.ic_default_music_dark
        } else {
            R.drawable.ic_default_music
        }
        AsyncImage(
            modifier = Modifier
                .size(45.dp)
                .padding(end = 8.dp),
            model = track.image,
            contentDescription = "Трек ${track.trackName}",
            placeholder = painterResource(iconRes),
            error = painterResource(iconRes)
        )
        Column(
            modifier = Modifier
                .padding(vertical = 14.dp)
                .weight(1f)
        ) {
            Text(
                track.trackName,
                fontSize = 16.sp,
                fontFamily = YsDisplay,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row {
                Text(
                    track.artistName,
                    fontSize = 11.sp,
                    fontFamily = YsDisplay,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_point),
                    modifier = Modifier
                        .padding(horizontal = 5.dp)
                        .align(Alignment.CenterVertically),
                    contentDescription = "Трек ${track.trackName}",
                    tint = MaterialTheme.colorScheme.secondary
                )
                Text(
                    track.trackTime,
                    fontSize = 11.sp,
                    fontFamily = YsDisplay,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                )
            }
        }
        Icon(
            modifier = Modifier
                .padding(start = 8.dp, end= 6.dp),
            painter = painterResource(id = R.drawable.ic_arrow_forward),
            contentDescription = stringResource(R.string.forward),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}
