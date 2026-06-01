package com.example.playlistmaker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = MainBlue,
    onPrimary = White,
    background = Black,
    onBackground = White,
    surface = White,
    onSurface = Black,
    onSurfaceVariant = Black,
    secondary = White
)

private val LightColorScheme = lightColorScheme(
    primary = MainBlue,
    onPrimary = White,
    background = White,
    onBackground = Black,
    surface = LightGray,
    onSurface = TextGray,
    onSurfaceVariant = Black,
    secondary = TextGray
)

@Composable
fun PlaylistMakerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}