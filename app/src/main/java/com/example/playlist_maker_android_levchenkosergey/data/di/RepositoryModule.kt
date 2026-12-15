package com.example.playlist_maker_android_levchenkosergey.data.di

import com.example.playlist_maker_android_levchenkosergey.data.DatabaseMock
import com.example.playlist_maker_android_levchenkosergey.data.NetworkClient
import com.example.playlist_maker_android_levchenkosergey.data.PlaylistsRepositoryImpl
import com.example.playlist_maker_android_levchenkosergey.data.SearchHistoryRepositoryImpl
import com.example.playlist_maker_android_levchenkosergey.data.network.ITunesApiService
import com.example.playlist_maker_android_levchenkosergey.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_levchenkosergey.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_levchenkosergey.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_levchenkosergey.domain.api.SearchHistoryRepository
import com.example.playlist_maker_android_levchenkosergey.domain.api.TracksRepository
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * DI-модуль слоя Data.
 */
val repositoryModule = module {
    single { DatabaseMock() }

    single<ITunesApiService> {
        Retrofit.Builder()
            .baseUrl("https://itunes.apple.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ITunesApiService::class.java)
    }
    single<NetworkClient> {
        RetrofitNetworkClient(get())
    }
    single<TracksRepository> {
        TracksRepositoryImpl(get(), get())
    }
    factory<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }
    factory<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl(get())
    }
}
