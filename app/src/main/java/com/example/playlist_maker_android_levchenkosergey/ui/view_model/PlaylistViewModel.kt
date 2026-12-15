package com.example.playlist_maker_android_levchenkosergey.ui.view_model

import androidx.lifecycle.ViewModel
import com.example.playlist_maker_android_levchenkosergey.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_levchenkosergey.domain.model.Playlist
import kotlinx.coroutines.flow.Flow

class PlaylistViewModel(
    private val playlistsRepository: PlaylistsRepository,
    private val playlistId: Long
) : ViewModel() {

    val playlist: Flow<Playlist?> = playlistsRepository.getPlaylist(playlistId)
}
