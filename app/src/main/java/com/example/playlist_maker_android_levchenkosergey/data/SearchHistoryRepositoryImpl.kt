package com.example.playlist_maker_android_levchenkosergey.data

import com.example.playlist_maker_android_levchenkosergey.domain.api.SearchHistoryRepository

class SearchHistoryRepositoryImpl(
    private val database: DatabaseMock
) : SearchHistoryRepository {

    override suspend fun getHistory(): List<String> {
        return database.getHistory()
    }

    override fun addToHistory(word: String) {
        database.addToHistory(word = word)
    }
}
