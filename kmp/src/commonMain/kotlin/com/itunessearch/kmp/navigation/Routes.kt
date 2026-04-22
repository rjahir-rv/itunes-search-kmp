package com.itunessearch.kmp.navigation

import kotlinx.serialization.Serializable


@Serializable
object Home


@Serializable
data class Result(val search: String)

@Serializable
data class Detail(
    val trackName: String? = null,
    val artWorkUrl100: String? = null,
    val longDescription: String? = null,
    val kind: String? = null,
)

