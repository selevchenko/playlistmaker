package com.example.playlist_maker_android_levchenkosergey.ui.search

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.example.playlist_maker_android_levchenkosergey.R
import com.example.playlist_maker_android_levchenkosergey.domain.model.Playlist
import com.example.playlist_maker_android_levchenkosergey.domain.model.Track
import com.example.playlist_maker_android_levchenkosergey.ui.components.ScreenHeader
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistHint
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistTextPrimary
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistWhite
import com.example.playlist_maker_android_levchenkosergey.ui.view_model.PlaylistsViewModel
import org.koin.androidx.compose.koinViewModel

/**
 * Экран деталей трека.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    track: Track,
    onBackClick: () -> Unit
) {
    val playlistsViewModel: PlaylistsViewModel = koinViewModel()
    var isFavorite by remember(track.id) { mutableStateOf(track.favorite) }
    var showBottomSheet by remember { mutableStateOf(false) }
    val playlists by playlistsViewModel.playlists.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PlaylistWhite)
    ) {
        ScreenHeader(
            title = "",
            onBackClick = onBackClick
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 26.dp)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (track.image.isBlank()) {
                TrackDetailsPlaceholder()
            } else {
                SubcomposeAsyncImage(
                    model = track.image,
                    contentDescription = track.trackName,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    loading = { TrackDetailsPlaceholder() },
                    error = { TrackDetailsPlaceholder() }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = track.trackName,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                color = PlaylistTextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = track.artistName,
                fontSize = 16.sp,
                color = PlaylistTextPrimary
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(51.dp)
                    .clip(CircleShape)
                    .background(Color(0x401A1B22))
                    .clickable { showBottomSheet = true },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_action_add_to_playlist),
                    contentDescription = stringResource(R.string.add_to_playlist),
                    modifier = Modifier.size(51.dp)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .size(51.dp)
                    .clip(CircleShape)
                    .background(Color(0x401A1B22))
                    .clickable {
                        val newValue = !isFavorite
                        isFavorite = newValue
                        playlistsViewModel.toggleFavorite(track, newValue)
                    },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(
                        if (isFavorite) R.drawable.ic_action_favorite_filled
                        else R.drawable.ic_action_favorite
                    ),
                    contentDescription = stringResource(R.string.add_to_favorites),
                    modifier = Modifier.size(51.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.duration),
                fontSize = 14.sp,
                color = PlaylistHint
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = track.trackTime,
                fontSize = 14.sp,
                color = PlaylistTextPrimary
            )
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            containerColor = PlaylistWhite,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                Text(
                    text = stringResource(R.string.add_to_playlist),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = PlaylistTextPrimary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                LazyColumn {
                    items(items = playlists, key = { playlist -> playlist.id }) { playlist ->
                        PlaylistSheetItem(
                            playlist = playlist,
                            onClick = {
                                playlistsViewModel.addTrackToPlaylist(track, playlist.id)
                                showBottomSheet = false
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TrackDetailsPlaceholder() {
    Image(
        painter = painterResource(R.drawable.ic_track_placeholder),
        contentDescription = null,
        modifier = Modifier.size(100.dp),
        contentScale = ContentScale.Fit
    )
}

@Composable
private fun PlaylistSheetItem(
    playlist: Playlist,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(45.dp),
            contentAlignment = Alignment.Center
        ) {
            if (playlist.coverImageUri == null) {
                Image(
                    painter = painterResource(R.drawable.ic_add_photo),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            } else {
                SubcomposeAsyncImage(
                    model = playlist.coverImageUri,
                    contentDescription = playlist.name,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(4.dp)),
                    contentScale = ContentScale.Crop,
                    loading = {
                        Image(
                            painter = painterResource(R.drawable.ic_add_photo),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    },
                    error = {
                        Image(
                            painter = painterResource(R.drawable.ic_add_photo),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    }
                )
            }
        }
        Spacer(modifier = Modifier.size(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = playlist.name,
                fontSize = 16.sp,
                color = PlaylistTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = pluralStringResource(
                    R.plurals.playlist_tracks_count,
                    playlist.tracks.size,
                    playlist.tracks.size
                ),
                fontSize = 11.sp,
                color = PlaylistHint
            )
        }
    }
}
