package com.example.playlist_maker_android_levchenkosergey.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.playlist_maker_android_levchenkosergey.domain.model.Track
import com.example.playlist_maker_android_levchenkosergey.ui.main.MainScreen
import com.example.playlist_maker_android_levchenkosergey.ui.playlists.FavoritesScreen
import com.example.playlist_maker_android_levchenkosergey.ui.playlists.NewPlaylistScreen
import com.example.playlist_maker_android_levchenkosergey.ui.playlists.PlaylistScreen
import com.example.playlist_maker_android_levchenkosergey.ui.playlists.PlaylistsScreen
import com.example.playlist_maker_android_levchenkosergey.ui.search.DetailsScreen
import com.example.playlist_maker_android_levchenkosergey.ui.search.SearchScreen
import com.example.playlist_maker_android_levchenkosergey.ui.setting.SettingsScreen
import com.google.gson.Gson
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

/**
 * Навигация приложения.
 */
@Composable
fun PlaylistHost(
    navController: NavHostController,
    gson: Gson
) {

    fun navigateTo(screen: Screen) {
        navController.navigate(screen.route)
    }

    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(route = Screen.Main.route) {
            MainScreen(
                onSearchClick = { navigateTo(Screen.Search) },
                onPlaylistsClick = { navigateTo(Screen.Playlists) },
                onFavoritesClick = { navigateTo(Screen.Favorites) },
                onSettingsClick = { navigateTo(Screen.Settings) }
            )
        }

        composable(route = Screen.Search.route) {
            SearchScreen(
                onTrackClick = { track ->
                    // Спецсимволы в названии трека не должны ломать маршрут.
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("${Screen.Details.route}/$trackJson")
                },
                onBackClick = { navigateBack() }
            )
        }

        composable(route = "${Screen.Details.route}/{trackJson}") { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                DetailsScreen(
                    track = track,
                    onBackClick = { navigateBack() }
                )
            }
        }

        composable(route = Screen.Settings.route) {
            SettingsScreen(onBackClick = { navigateBack() })
        }

        composable(route = Screen.Favorites.route) {
            FavoritesScreen(
                onTrackClick = { track ->
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("${Screen.Details.route}/$trackJson")
                }
            )
        }

        composable(route = Screen.Playlists.route) {
            PlaylistsScreen(
                onAddPlaylistClick = { navigateTo(Screen.NewPlaylist) },
                onPlaylistClick = { playlistId ->
                    navController.navigate("${Screen.Playlist.route}/$playlistId")
                },
                onBackClick = { navigateBack() }
            )
        }

        composable(
            route = "${Screen.Playlist.route}/{playlistId}",
            arguments = listOf(
                navArgument("playlistId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId") ?: 0L
            PlaylistScreen(
                modifier = Modifier,
                playlistViewModel = koinViewModel { parametersOf(playlistId) },
                onTrackClick = { track ->
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("${Screen.Details.route}/$trackJson")
                },
                onBackClick = { navigateBack() }
            )
        }

        composable(route = Screen.NewPlaylist.route) {
            NewPlaylistScreen(
                onPlaylistCreated = { navigateBack() },
                onBackClick = { navigateBack() }
            )
        }
    }
}
