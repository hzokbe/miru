package com.hzokbe.miru.responses

import java.util.*

data class UserResponse(
    val id: UUID,
    val username: String,
    val animes: List<AnimeResponse> = listOf(),
    val mangas: List<MangaResponse> = listOf(),
    val favoriteAnimes: List<AnimeResponse> = listOf(),
)
