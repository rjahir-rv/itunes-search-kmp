package com.itunessearch.kmp.useCase

import com.itunessearch.kmp.model.ItunesModel
import com.itunessearch.kmp.repository.ItunesRepository

class GetItunes(private val itunesRepository: ItunesRepository) {
    suspend operator fun invoke(search: String): List<ItunesModel> = itunesRepository.search(search)
}