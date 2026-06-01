package com.example.playlistmaker.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R
import com.example.playlistmaker.creator.App
import com.example.playlistmaker.ui.theme.YsDisplay

@Composable
fun Error(description: String) {
    Column(
        modifier = Modifier
            .padding(top = 102.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val iconRes = if (App.getCurrentTheme()) {
            R.drawable.ic_search_nothing_find_dark
        } else {
            R.drawable.ic_search_nothing_find
        }
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = description,
            modifier = Modifier
                .size(120.dp)
                .padding(bottom = 16.dp)
        )
        Text(
            text = description,
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 19.sp,
            fontFamily = YsDisplay,
            fontWeight = FontWeight.Medium,
        )
    }
}
