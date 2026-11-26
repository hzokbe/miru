package com.hzokbe.miru.controllers

import com.hzokbe.miru.requests.AddAnimeToListRequest
import com.hzokbe.miru.services.UsersService
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/users")
class UsersController(private val service: UsersService) {
    @PostMapping("/{userId}/animes")
    fun addAnimeToList(
        @PathVariable userId: UUID,
        @RequestBody request: AddAnimeToListRequest
    ) =
        service.addAnimeToList(userId, request)
}
