package com.itunessearch.kmp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itunessearch.kmp.model.ItunesModel
import com.itunessearch.kmp.useCase.GetItunes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val getItunes: GetItunes) : ViewModel() {
    private val _itunesList = MutableStateFlow<List<ItunesModel>>(emptyList())
    val itunesList: StateFlow<List<ItunesModel>> = _itunesList

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    val filteredList: StateFlow<List<ItunesModel>> = combine(itunesList, searchQuery) { list, query ->
        if (query.isBlank()) list else list.filter { it.trackName?.contains(query, ignoreCase = true) == true }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getSearch(search: String) {
        _isLoading.value = true
        viewModelScope.launch {
            _itunesList.value = getItunes(search)
            _isLoading.value = false
        }
    }

    fun onSearch(query: String) {
        _searchQuery.value = query
    }
}