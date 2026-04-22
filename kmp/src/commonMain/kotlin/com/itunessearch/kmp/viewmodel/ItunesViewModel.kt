package com.itunessearch.kmp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itunessearch.kmp.model.ApiResponse
import com.itunessearch.kmp.model.ItunesModel
import com.itunessearch.kmp.network.NetworkClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.encodeURLParameter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ItunesViewModel : ViewModel(){
    private val _itunesList = MutableStateFlow<List<ItunesModel>>(emptyList())
    val itunesList: StateFlow<List<ItunesModel>> = _itunesList

    fun getSearch(search: String) {
        val encodeSearch = search.encodeURLParameter()
        val url = "https://itunes.apple.com/search?term=$encodeSearch"
        viewModelScope.launch {
            val client = NetworkClient().httpClient
            val response = client.get(url).body<ApiResponse>()
            _itunesList.value = response.results
        }
    }



}