package com.example.playlist_maker_android_levchenkosergey.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlist_maker_android_levchenkosergey.domain.api.SearchHistoryRepository
import com.example.playlist_maker_android_levchenkosergey.domain.api.TracksRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

/**
 * ViewModel экрана поиска.
 */
@OptIn(FlowPreview::class)
class SearchViewModel(
    private val trackRepository: TracksRepository,
    private val searchHistoryRepository: SearchHistoryRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState: StateFlow<SearchState> = _searchScreenState.asStateFlow()

    private var searchJob: Job? = null

    init {
        viewModelScope.launch {
            _searchQuery
                .debounce(1000)
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isNotEmpty()) {
                        performSearch(query)
                    }
                }
        }
    }

    fun updateQuery(query: String) {
        if (query == _searchQuery.value) return

        _searchQuery.value = query
        searchJob?.cancel()
        if (query.isEmpty()) {
            _searchScreenState.value = SearchState.Initial
        } else {
            _searchScreenState.value = SearchState.Searching
        }
    }

    fun clearSearch() {
        _searchQuery.value = ""
        searchJob?.cancel()
        _searchScreenState.value = SearchState.Initial
    }

    suspend fun getHistoryList(): List<String> = searchHistoryRepository.getHistory()

    fun retrySearch() {
        val query = _searchQuery.value
        if (query.isNotEmpty()) {
            performSearch(query, addToHistory = false)
        }
    }

    private fun performSearch(request: String, addToHistory: Boolean = true) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch(Dispatchers.IO) {
            try {
                _searchScreenState.value = SearchState.Searching
                if (addToHistory) {
                    searchHistoryRepository.addToHistory(request)
                }
                val list = trackRepository.searchTracks(expression = request)
                _searchScreenState.value = SearchState.Success(foundList = list)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _searchScreenState.value = SearchState.Fail(e.message.toString())
            }
        }
    }
}
