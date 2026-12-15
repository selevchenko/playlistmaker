package com.example.playlist_maker_android_levchenkosergey.data.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO трека.
 */
data class TrackDto(
    @SerializedName("trackId")
    val id: Long? = null,
    val trackName: String? = null,
    val artistName: String? = null,
    val trackTimeMillis: Long? = null,
    val artworkUrl100: String? = null
)
