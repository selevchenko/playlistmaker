package com.example.playlist_maker_android_levchenkosergey.data.dto

/**
 * Базовый ответ сервера.
 */
open class BaseResponse {
    var resultCode = 0
    var errorMessage: String? = null
}
