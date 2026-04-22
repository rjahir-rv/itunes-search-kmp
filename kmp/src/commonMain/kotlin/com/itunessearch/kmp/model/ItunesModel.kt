package com.itunessearch.kmp.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItunesModel(
    val trackName: String? = null,
    @SerialName("artworkUrl100")
    val artWorkUrl100: String? = null,
    val longDescription: String? = null,
    val kind: String? = null,
)

@Serializable
data class ApiResponse(val results: List<ItunesModel> = emptyList())