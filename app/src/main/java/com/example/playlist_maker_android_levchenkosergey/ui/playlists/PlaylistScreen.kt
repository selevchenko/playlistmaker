package com.example.playlist_maker_android_levchenkosergey.ui.playlists

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlist_maker_android_levchenkosergey.domain.model.Playlist
import com.example.playlist_maker_android_levchenkosergey.domain.model.Track
import com.example.playlist_maker_android_levchenkosergey.ui.components.ScreenHeader
import com.example.playlist_maker_android_levchenkosergey.ui.search.TrackListItem
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistHint
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistSearchField
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistTextPrimary
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistWhite
import com.example.playlist_maker_android_levchenkosergey.ui.view_model.PlaylistViewModel

@Composable
fun PlaylistScreen(
    modifier: Modifier = Modifier,
    playlistViewModel: PlaylistViewModel,
    onTrackClick: (Track) -> Unit,
    onBackClick: () -> Unit
) {
    val playlist by playlistViewModel.playlist.collectAsState(initial = null)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PlaylistWhite)
    ) {
        ScreenHeader(
            title = "",
            onBackClick = onBackClick
        )

        playlist?.let { currentPlaylist ->
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                item {
                    PlaylistHeader(playlist = currentPlaylist)
                }
                items(
                    items = currentPlaylist.tracks,
                    key = { track -> track.id }
                ) { track ->
                    TrackListItem(
                        track = track,
                        onClick = { onTrackClick(track) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaylistHeader(playlist: Playlist) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp))
                .background(PlaylistSearchField),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.QueueMusic,
                contentDescription = null,
                tint = PlaylistHint,
                modifier = Modifier.size(80.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = playlist.name,
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = PlaylistTextPrimary
        )

        if (playlist.description.isNotBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = playlist.description,
                fontSize = 16.sp,
                color = PlaylistHint
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
