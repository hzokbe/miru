package com.hzokbe.miru.controllers

import com.hzokbe.miru.requests.AddAnimeToListRequest
import com.hzokbe.miru.requests.AddMangaToListRequest
import com.hzokbe.miru.services.UsersService
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/users")
class UsersController(private val service: UsersService) {
    @PostMapping("/{userId}/animes/list")
    fun addAnimeToList(
        @PathVariable userId: UUID,
        @RequestBody request: AddAnimeToListRequest
    ) =
        service.addAnimeToList(userId, request)

    @PostMapping("/{userId}/mangas/list")
    fun addMangaToList(
        @PathVariable userId: UUID,
        @RequestBody request: AddMangaToListRequest
    ) =
        service.addMangaToList(userId, request)

    @PostMapping("/{userId}/animes/favorites")
    fun favorite(
        @PathVariable userId: UUID,
        @RequestBody request: AddAnimeToListRequest
    ) =
        service.favorite(userId, request)
}
