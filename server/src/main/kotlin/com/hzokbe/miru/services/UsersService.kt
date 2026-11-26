package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.AnimeAlreadyInUserListException
import com.hzokbe.miru.exceptions.AnimeNotFoundException
import com.hzokbe.miru.exceptions.UserNotFoundException
import com.hzokbe.miru.repositories.AnimesRepository
import com.hzokbe.miru.repositories.UserRepository
import com.hzokbe.miru.requests.AddAnimeToListRequest
import com.hzokbe.miru.responses.UserResponse
import org.springframework.stereotype.Service
import java.util.*

@Service
class UsersService(private val repository: UserRepository, private val animesRepository: AnimesRepository) {
    fun addAnimeToList(userId: UUID, request: AddAnimeToListRequest): UserResponse {
        val optionalUser = repository.findById(userId)

        if (optionalUser.isEmpty) {
            throw UserNotFoundException()
        }

        val optionalAnime = animesRepository.findById(request.animeId)

        if (optionalAnime.isEmpty) {
            throw AnimeNotFoundException()
        }

        val user = optionalUser.get()

        val anime = optionalAnime.get()

        if (user.animes.contains(anime)) {
            throw AnimeAlreadyInUserListException()
        }

        user.animes.add(anime)

        return repository.save(user).toResponse()
    }
}
