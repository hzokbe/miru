package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.*
import com.hzokbe.miru.repositories.AnimesRepository
import com.hzokbe.miru.repositories.MangasRepository
import com.hzokbe.miru.repositories.UserRepository
import com.hzokbe.miru.requests.AddAnimeToListRequest
import com.hzokbe.miru.requests.AddMangaToListRequest
import com.hzokbe.miru.responses.UserResponse
import org.springframework.stereotype.Service
import java.util.*

@Service
class UsersService(
    private val repository: UserRepository,
    private val animesRepository: AnimesRepository,
    private val mangasRepository: MangasRepository
) {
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

    fun addMangaToList(userId: UUID, request: AddMangaToListRequest): UserResponse {
        val optionalUser = repository.findById(userId)

        if (optionalUser.isEmpty) {
            throw UserNotFoundException()
        }

        val optionalManga = mangasRepository.findById(request.mangaId)

        if (optionalManga.isEmpty) {
            throw MangaNotFoundException()
        }

        val user = optionalUser.get()

        val manga = optionalManga.get()

        if (user.mangas.contains(manga)) {
            throw MangaAlreadyInUserListException()
        }

        user.mangas.add(manga)

        return repository.save(user).toResponse()
    }

    fun favorite(userId: UUID, request: AddAnimeToListRequest): UserResponse {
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

        if (user.favoriteAnimes.contains(anime)) {
            throw AnimeAlreadyInFavoritesException()
        }

        user.favoriteAnimes.add(anime)

        return repository.save(user).toResponse()
    }
}
