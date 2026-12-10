package com.example.playlist_maker_android_levchenkosergey.data.di

import com.example.playlist_maker_android_levchenkosergey.data.DatabaseMock
import com.example.playlist_maker_android_levchenkosergey.data.NetworkClient
import com.example.playlist_maker_android_levchenkosergey.data.PlaylistsRepositoryImpl
import com.example.playlist_maker_android_levchenkosergey.data.SearchHistoryRepositoryImpl
import com.example.playlist_maker_android_levchenkosergey.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_levchenkosergey.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_levchenkosergey.domain.api.PlaylistsRepository
import com.example.playlist_maker_android_levchenkosergey.domain.api.SearchHistoryRepository
import com.example.playlist_maker_android_levchenkosergey.domain.api.TracksRepository
import org.koin.dsl.module

/**
 * DI-модуль слоя Data.
 */
val repositoryModule = module {
    single { DatabaseMock() }

    factory<NetworkClient> {
        RetrofitNetworkClient()
    }
    factory<TracksRepository> {
        TracksRepositoryImpl(get())
    }
    factory<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }
    factory<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl(get())
    }
}
