package com.example.playlistmaker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.playlistmaker.creator.App
import com.example.playlistmaker.ui.screen.FavoritesScreen
import com.example.playlistmaker.ui.screen.MainScreen
import com.example.playlistmaker.ui.screen.NewPlaylistScreen
import com.example.playlistmaker.ui.screen.PlaylistDetailsScreen
import com.example.playlistmaker.ui.screen.PlaylistsScreen
import com.example.playlistmaker.ui.screen.SettingsScreen
import com.example.playlistmaker.ui.screen.SearchScreen
import com.example.playlistmaker.ui.screen.TrackDetailsScreen
import com.example.playlistmaker.ui.view_model.ThemeViewModel

@Composable
fun PlaylistHost(
    navController: NavHostController,
    themeViewModel: ThemeViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.route
    ) {
        composable(Screen.MAIN.route) {
            MainScreen(
                onSearchClick = { navController.navigate(Screen.SEARCH.route) },
                onSettingsClick = { navController.navigate(Screen.SETTINGS.route) },
                onPlaylistsClick = { navController.navigate(Screen.PLAYLISTS.route) },
                onFavoritesClick = { navController.navigate(Screen.FAVORITES.route) }
            )
        }

        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackPressed = { navController.popBackStack() },
                onTrackClick = { trackId ->
                    navController.navigate(Screen.TRACK_DETAILS.createRoute(trackId))
                }
            )
        }
        composable(
            route = Screen.TRACK_DETAILS.route,
            arguments = listOf(navArgument("trackId") { type = NavType.LongType })
        ) { backStackEntry ->
            val trackId = backStackEntry.arguments?.getLong("trackId")
                ?: return@composable
            TrackDetailsScreen(
                trackId = trackId,
                onBackPressed = { navController.popBackStack() }
            )
        }

        composable(Screen.PLAYLISTS.route) {
            PlaylistsScreen(
                onBackPressed = { navController.popBackStack() },
                onAddNewPlaylist = { navController.navigate(Screen.NEW_PLAYLIST.route) },
                onPlaylistClick = { playlist ->
                    navController.navigate(Screen.PLAYLIST_DETAILS.createRoute(playlist.id))
                }
            )
        }
        composable(
            route = Screen.PLAYLIST_DETAILS.route,
            arguments = listOf(navArgument("playlistId") { type = NavType.LongType })
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId")
                ?: return@composable
            PlaylistDetailsScreen(
                playlistId = playlistId,
                onBackPressed = { navController.popBackStack() },
                onTrackClick = { trackId ->
                    navController.navigate(Screen.TRACK_DETAILS.createRoute(trackId))
                }
            )
        }
        composable(Screen.NEW_PLAYLIST.route) {
            NewPlaylistScreen(
                onBackPressed = { navController.popBackStack() }
            )
        }
        composable(Screen.FAVORITES.route) {
            FavoritesScreen(
                onBackPressed = { navController.popBackStack() },
                onTrackClick = { trackId ->
                    navController.navigate(Screen.TRACK_DETAILS.createRoute(trackId))
                }
            )
        }
        composable(Screen.SETTINGS.route) {
            SettingsScreen(
                onBackPressed = { navController.popBackStack() },
                isDarkTheme = themeViewModel.isDarkTheme,
                onThemeChange = { isDark ->
                    App.switchTheme(isDark)
                    themeViewModel.updateTheme()
                }
            )
        }
    }
}
