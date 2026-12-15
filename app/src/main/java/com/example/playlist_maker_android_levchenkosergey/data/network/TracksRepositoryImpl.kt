package com.example.playlist_maker_android_levchenkosergey.data.network

import com.example.playlist_maker_android_levchenkosergey.data.DatabaseMock
import com.example.playlist_maker_android_levchenkosergey.data.NetworkClient
import com.example.playlist_maker_android_levchenkosergey.data.dto.TracksSearchRequest
import com.example.playlist_maker_android_levchenkosergey.data.dto.TracksSearchResponse
import com.example.playlist_maker_android_levchenkosergey.domain.api.TracksRepository
import com.example.playlist_maker_android_levchenkosergey.domain.model.Track
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    private val database: DatabaseMock
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode == 200 && response is TracksSearchResponse) {
            return response.results.orEmpty().mapIndexed { index, dto ->
                Track(
                    id = dto.id ?: -(index + 1).toLong(),
                    trackName = dto.trackName.orEmpty(),
                    artistName = dto.artistName.orEmpty(),
                    trackTime = formatTrackTime(dto.trackTimeMillis),
                    image = dto.artworkUrl100.orEmpty()
                )
            }
        }
        throw Exception(response.errorMessage ?: "Search failed with code ${response.resultCode}")
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return database.getFavoriteTracks()
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        database.addTrackToPlaylist(trackId = track.id, playlistId = playlistId)
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) {
        database.removeTrackFromPlaylist(trackId = track.id)
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.insertTrack(track.copy(favorite = isFavorite))
    }
}

private fun formatTrackTime(trackTimeMillis: Long?): String {
    if (trackTimeMillis == null) return ""
    return SimpleDateFormat("mm:ss", Locale.getDefault()).format(trackTimeMillis)
}
