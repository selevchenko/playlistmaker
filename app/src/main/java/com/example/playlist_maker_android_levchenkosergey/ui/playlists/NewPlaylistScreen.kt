package com.example.playlist_maker_android_levchenkosergey.ui.playlists

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlist_maker_android_levchenkosergey.R
import com.example.playlist_maker_android_levchenkosergey.ui.components.ScreenHeader
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistBlue
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistDisabled
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistHint
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistTextPrimary
import com.example.playlist_maker_android_levchenkosergey.ui.theme.PlaylistWhite
import com.example.playlist_maker_android_levchenkosergey.ui.view_model.PlaylistsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun NewPlaylistScreen(
    onPlaylistCreated: () -> Unit,
    onBackClick: () -> Unit
) {
    val playlistsViewModel: PlaylistsViewModel = koinViewModel()
    var name by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PlaylistWhite)
    ) {
        ScreenHeader(
            title = stringResource(R.string.new_playlist_title),
            onBackClick = onBackClick
        )

        Spacer(modifier = Modifier.height(132.dp))

        Image(
            painter = painterResource(R.drawable.ic_add_photo),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .size(100.dp)
        )

        Spacer(modifier = Modifier.height(138.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            PlaylistTextField(
                value = name,
                onValueChange = { name = it },
                label = stringResource(R.string.playlist_name)
            )

            Spacer(modifier = Modifier.height(16.dp))

            PlaylistTextField(
                value = description,
                onValueChange = { description = it },
                label = stringResource(R.string.playlist_description)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                playlistsViewModel.createNewPlayList(name.trim(), description.trim())
                onPlaylistCreated()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(44.dp),
            enabled = name.isNotBlank(),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PlaylistBlue,
                contentColor = Color.White,
                disabledContainerColor = PlaylistDisabled,
                disabledContentColor = Color.White
            )
        ) {
            Text(
                text = stringResource(R.string.save),
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun PlaylistTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {
    val isEmpty = value.isEmpty()
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        label = {
            Text(
                text = label,
                fontSize = 14.sp
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(4.dp),
        textStyle = TextStyle(
            fontSize = 14.sp,
            color = PlaylistTextPrimary
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = PlaylistTextPrimary,
            unfocusedTextColor = PlaylistTextPrimary,
            cursorColor = PlaylistBlue,
            focusedBorderColor = PlaylistBlue,
            unfocusedBorderColor = if (isEmpty) PlaylistHint else PlaylistBlue,
            focusedLabelColor = PlaylistBlue,
            unfocusedLabelColor = if (isEmpty) PlaylistTextPrimary else PlaylistBlue,
            focusedContainerColor = PlaylistWhite,
            unfocusedContainerColor = PlaylistWhite
        )
    )
}
