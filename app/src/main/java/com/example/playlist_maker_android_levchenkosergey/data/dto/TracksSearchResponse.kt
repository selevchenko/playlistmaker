package com.example.playlist_maker_android_levchenkosergey.data.dto

/**
 * Ответ с найденными треками.
 */
class TracksSearchResponse(
    val resultCount: Int = 0,
    val results: List<TrackDto>? = null
) : BaseResponse()
