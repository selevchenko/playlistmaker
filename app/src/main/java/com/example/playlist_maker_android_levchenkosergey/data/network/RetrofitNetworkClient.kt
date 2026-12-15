package com.example.playlist_maker_android_levchenkosergey.data.network

import com.example.playlist_maker_android_levchenkosergey.data.NetworkClient
import com.example.playlist_maker_android_levchenkosergey.data.dto.BaseResponse
import com.example.playlist_maker_android_levchenkosergey.data.dto.TracksSearchRequest
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

class RetrofitNetworkClient(
    private val api: ITunesApiService
) : NetworkClient {

    override suspend fun doRequest(dto: Any): BaseResponse {
        if (dto !is TracksSearchRequest) {
            return BaseResponse().apply {
                resultCode = 400
                errorMessage = "Invalid request type"
            }
        }
        return try {
            api.searchTracks(
                query = dto.expression,
                media = "music",
                entity = "song",
                limit = 50
            ).apply { resultCode = 200 }
        } catch (e: CancellationException) {
            throw e
        } catch (e: HttpException) {
            BaseResponse().apply {
                resultCode = e.code()
                errorMessage = e.message()
            }
        } catch (e: IOException) {
            BaseResponse().apply {
                resultCode = -1
                errorMessage = e.message
            }
        } catch (e: Exception) {
            BaseResponse().apply {
                resultCode = -2
                errorMessage = e.message
            }
        }
    }
}
