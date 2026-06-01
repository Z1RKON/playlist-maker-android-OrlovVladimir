package com.example.playlistmaker.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R
import com.example.playlistmaker.ui.theme.YsDisplay

@Composable
fun MenuItem(
    text: String,
    iconPainter: Painter,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 20.dp)
                .padding(start = 28.dp)
        ) {
            Icon(
                painter = iconPainter,
                modifier = Modifier
                    .align(Alignment.CenterVertically),
                contentDescription = text,
                tint = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = text,
                fontSize = 22.sp,
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = YsDisplay,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Icon(
            modifier = Modifier
                .padding(end=36.dp),
            painter = painterResource(id = R.drawable.ic_arrow_forward),
            contentDescription = stringResource(R.string.forward),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}