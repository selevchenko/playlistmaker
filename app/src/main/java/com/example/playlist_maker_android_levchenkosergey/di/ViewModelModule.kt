package com.example.playlist_maker_android_levchenkosergey.di

import com.example.playlist_maker_android_levchenkosergey.ui.view_model.PlaylistViewModel
import com.example.playlist_maker_android_levchenkosergey.ui.view_model.PlaylistsViewModel
import com.example.playlist_maker_android_levchenkosergey.ui.view_model.SearchViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * DI-модуль ViewModel.
 */
val viewModelModule = module {
    viewModel {
        SearchViewModel(get(), get())
    }
    viewModel {
        PlaylistsViewModel(get(), get())
    }
    viewModel { (playlistId: Long) ->
        PlaylistViewModel(get(), playlistId)
    }
}
