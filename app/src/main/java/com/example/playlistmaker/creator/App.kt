package com.example.playlistmaker.creator

import android.app.Application
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.core.content.edit

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        Creator.init(this)
        sharedPreferences = getSharedPreferences(PLAYLIST_MAKER_PREFERENCES, MODE_PRIVATE)
        restoreTheme()
    }

    private fun restoreTheme() {
        isDarkTheme = sharedPreferences.getBoolean("dark_theme", false)
        applyThemeToSystem()
    }

    private fun applyThemeToSystem() {
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkTheme) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
    }

    companion object {
        private const val PLAYLIST_MAKER_PREFERENCES = "playlist_maker_preferences"
        private lateinit var sharedPreferences: SharedPreferences

        fun getSharedPreferences(): SharedPreferences {
            return sharedPreferences
        }
        var isDarkTheme by mutableStateOf(false)
            private set

        fun switchTheme(darkThemeEnabled: Boolean) {
            isDarkTheme = darkThemeEnabled
            applyThemeToSystem()
            sharedPreferences.edit {
                putBoolean("dark_theme", isDarkTheme)
            }
        }

        private fun applyThemeToSystem() {
            AppCompatDelegate.setDefaultNightMode(
                if (isDarkTheme) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        fun getCurrentTheme(): Boolean = isDarkTheme
    }
}