package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.*
import com.hzokbe.miru.fixtures.AnimesFixture
import com.hzokbe.miru.fixtures.MangasFixture
import com.hzokbe.miru.fixtures.UsersFixture
import com.hzokbe.miru.repositories.AnimesRepository
import com.hzokbe.miru.repositories.MangasRepository
import com.hzokbe.miru.repositories.UserRepository
import com.hzokbe.miru.requests.AddAnimeToListRequest
import com.hzokbe.miru.requests.AddMangaToListRequest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import java.util.*
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@ExtendWith(MockitoExtension::class)
class UsersServiceTest {
    @Mock
    private lateinit var repository: UserRepository

    @Mock
    private lateinit var animesRepository: AnimesRepository

    @Mock
    private lateinit var mangasRepository: MangasRepository

    @InjectMocks
    private lateinit var service: UsersService

    @Test
    fun `addAnimeToList should throw UserNotFoundException when user does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(repository.findById(userId)).thenReturn(Optional.empty())

        assertThrows<UserNotFoundException> { service.addAnimeToList(userId, request) }

        verify(repository, times(1)).findById(userId)

        verifyNoInteractions(animesRepository)
    }

    @Test
    fun `addAnimeToList should throw AnimeNotFoundException when anime does not exist`() {
        val user = UsersFixture.user()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(animesRepository.findById(request.animeId)).thenReturn(Optional.empty())

        assertThrows<AnimeNotFoundException> { service.addAnimeToList(user.id, request) }

        verify(repository, times(1)).findById(user.id)

        verify(animesRepository, times(1)).findById(request.animeId)

        verify(repository, never()).save(user)
    }

    @Test
    fun `addAnimeToList should throw AnimeAlreadyInUserListException when anime is already in user list`() {
        val user = UsersFixture.user()

        val anime = AnimesFixture.animes[0]

        user.animes.add(anime)

        val request = AddAnimeToListRequest(anime.id)

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(animesRepository.findById(anime.id)).thenReturn(Optional.of(anime))

        assertThrows<AnimeAlreadyInUserListException> { service.addAnimeToList(user.id, request) }

        verify(repository, never()).save(user)
    }

    @Test
    fun `addAnimeToList should add anime to user list and return user mapped to UserResponse when anime is not in list`() {
        val user = UsersFixture.user()

        val anime = AnimesFixture.animes[0]

        val request = AddAnimeToListRequest(anime.id)

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(animesRepository.findById(anime.id)).thenReturn(Optional.of(anime))

        `when`(repository.save(user)).thenReturn(user)

        val actual = service.addAnimeToList(user.id, request)

        assertEquals(user.toResponse(), actual)

        assertTrue(user.animes.contains(anime))

        verify(repository, times(1)).findById(user.id)

        verify(animesRepository, times(1)).findById(anime.id)

        verify(repository, times(1)).save(user)
    }

    @Test
    fun `addMangaToList should throw UserNotFoundException when user does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddMangaToListRequest(UUID.randomUUID())

        `when`(repository.findById(userId)).thenReturn(Optional.empty())

        assertThrows<UserNotFoundException> { service.addMangaToList(userId, request) }

        verify(repository, times(1)).findById(userId)

        verifyNoInteractions(mangasRepository)
    }

    @Test
    fun `addMangaToList should throw MangaNotFoundException when anime does not exist`() {
        val user = UsersFixture.user()

        val request = AddMangaToListRequest(UUID.randomUUID())

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(mangasRepository.findById(request.mangaId)).thenReturn(Optional.empty())

        assertThrows<MangaNotFoundException> { service.addMangaToList(user.id, request) }

        verify(repository, times(1)).findById(user.id)

        verify(mangasRepository, times(1)).findById(request.mangaId)

        verify(repository, never()).save(user)
    }

    @Test
    fun `addMangaToList should throw AnimeAlreadyInUserListException when anime is already in user list`() {
        val user = UsersFixture.user()

        val manga = MangasFixture.mangas[0]

        user.mangas.add(manga)

        val request = AddMangaToListRequest(manga.id)

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(mangasRepository.findById(manga.id)).thenReturn(Optional.of(manga))

        assertThrows<MangaAlreadyInUserListException> { service.addMangaToList(user.id, request) }

        verify(repository, never()).save(user)
    }

    @Test
    fun `addMangaToList should add manga to user list and return user mapped to UserResponse when manga is not in list`() {
        val user = UsersFixture.user()

        val manga = MangasFixture.mangas[0]

        val request = AddMangaToListRequest(manga.id)

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(mangasRepository.findById(manga.id)).thenReturn(Optional.of(manga))

        `when`(repository.save(user)).thenReturn(user)

        val actual = service.addMangaToList(user.id, request)

        assertEquals(user.toResponse(), actual)

        assertTrue(user.mangas.contains(manga))

        verify(repository, times(1)).findById(user.id)

        verify(mangasRepository, times(1)).findById(manga.id)

        verify(repository, times(1)).save(user)
    }

    @Test
    fun `favorite should throw UserNotFoundException when user does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(repository.findById(userId)).thenReturn(Optional.empty())

        assertThrows<UserNotFoundException> { service.favorite(userId, request) }

        verify(repository, times(1)).findById(userId)

        verifyNoInteractions(animesRepository)
    }

    @Test
    fun `favorite should throw AnimeNotFoundException when anime does not exist`() {
        val user = UsersFixture.user()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(animesRepository.findById(request.animeId)).thenReturn(Optional.empty())

        assertThrows<AnimeNotFoundException> { service.favorite(user.id, request) }

        verify(repository, times(1)).findById(user.id)

        verify(animesRepository, times(1)).findById(request.animeId)

        verify(repository, never()).save(user)
    }

    @Test
    fun `favorite should throw AnimeAlreadyInFavoritesException when anime is already in favorites`() {
        val user = UsersFixture.user()

        val anime = AnimesFixture.animes[0]

        user.favoriteAnimes.add(anime)

        val request = AddAnimeToListRequest(anime.id)

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(animesRepository.findById(anime.id)).thenReturn(Optional.of(anime))

        assertThrows<AnimeAlreadyInFavoritesException> { service.favorite(user.id, request) }

        verify(repository, never()).save(user)
    }

    @Test
    fun `favorite should add anime to favorites and return user mapped to UserResponse when anime is not in favorites`() {
        val user = UsersFixture.user()

        val anime = AnimesFixture.animes[0]

        val request = AddAnimeToListRequest(anime.id)

        `when`(repository.findById(user.id)).thenReturn(Optional.of(user))

        `when`(animesRepository.findById(anime.id)).thenReturn(Optional.of(anime))

        `when`(repository.save(user)).thenReturn(user)

        val actual = service.favorite(user.id, request)

        assertEquals(user.toResponse(), actual)

        assertTrue(user.favoriteAnimes.contains(anime))

        verify(repository, times(1)).findById(user.id)

        verify(animesRepository, times(1)).findById(anime.id)

        verify(repository, times(1)).save(user)
    }
}
