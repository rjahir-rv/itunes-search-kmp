package com.itunessearch.kmp.repository

import com.itunessearch.kmp.model.ItunesModel
import com.itunessearch.kmp.network.ItunesApi

class ItunesRepository(private val itunes : ItunesApi) {
    suspend fun search (search: String): List<ItunesModel> = itunes.search(search)
}