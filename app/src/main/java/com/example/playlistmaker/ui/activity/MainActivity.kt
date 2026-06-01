package com.example.playlistmaker.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.playlistmaker.ui.theme.PlaylistMakerTheme
import androidx.navigation.compose.rememberNavController
import com.example.playlistmaker.ui.navigation.PlaylistHost
import com.example.playlistmaker.ui.view_model.ThemeViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = viewModel()

            PlaylistMakerTheme(darkTheme = themeViewModel.isDarkTheme) {
                Surface(modifier = Modifier.safeDrawingPadding()) {
                    val navController = rememberNavController()
                    PlaylistHost(navController, themeViewModel)
                }
            }
        }
    }
}
