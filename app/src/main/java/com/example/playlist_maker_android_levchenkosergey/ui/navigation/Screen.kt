package com.example.playlist_maker_android_levchenkosergey.ui.navigation

/**
 * Экраны приложения и их маршруты.
 */
enum class Screen(val route: String) {
    Main("main"),
    Search("search"),
    Settings("settings"),
    Favorites("favorites"),
    Playlists("playlists"),
    Playlist("playlist"),
    NewPlaylist("new_playlist"),
    Details("details")
}
