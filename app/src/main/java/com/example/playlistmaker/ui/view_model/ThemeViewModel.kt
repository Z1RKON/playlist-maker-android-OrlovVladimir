package com.example.playlistmaker.ui.view_model

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.example.playlistmaker.creator.App

class ThemeViewModel : ViewModel() {
    var isDarkTheme by mutableStateOf(App.isDarkTheme)
        private set

    fun updateTheme() {
        isDarkTheme = App.isDarkTheme
    }
}