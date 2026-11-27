package com.hzokbe.miru.controllers

import com.hzokbe.miru.exceptions.*
import com.hzokbe.miru.fixtures.AnimesFixture
import com.hzokbe.miru.fixtures.MangasFixture
import com.hzokbe.miru.fixtures.UsersFixture
import com.hzokbe.miru.requests.AddAnimeToListRequest
import com.hzokbe.miru.requests.AddMangaToListRequest
import com.hzokbe.miru.services.UsersService
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import java.util.*
import kotlin.test.assertEquals

@ExtendWith(MockitoExtension::class)
class UsersControllerTest {
    @Mock
    private lateinit var service: UsersService

    @InjectMocks
    private lateinit var controller: UsersController

    @Test
    fun `addAnimeToList should return user response when service adds anime to list`() {
        val user = UsersFixture.user()

        val anime = AnimesFixture.animes[0]

        val request = AddAnimeToListRequest(anime.id)

        user.animes.add(anime)

        val expected = user.toResponse()

        `when`(service.addAnimeToList(user.id, request)).thenReturn(expected)

        val actual = controller.addAnimeToList(user.id, request)

        assertEquals(expected, actual)

        verify(service, times(1)).addAnimeToList(user.id, request)
    }

    @Test
    fun `addAnimeToList should propagate UserNotFoundException when user does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(service.addAnimeToList(userId, request)).thenThrow(UserNotFoundException())

        assertThrows<UserNotFoundException> { controller.addAnimeToList(userId, request) }

        verify(service, times(1)).addAnimeToList(userId, request)
    }

    @Test
    fun `addAnimeToList should propagate AnimeNotFoundException when anime does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(service.addAnimeToList(userId, request)).thenThrow(AnimeNotFoundException())

        assertThrows<AnimeNotFoundException> { controller.addAnimeToList(userId, request) }

        verify(service, times(1)).addAnimeToList(userId, request)
    }

    @Test
    fun `addAnimeToList should propagate AnimeAlreadyInUserListException when anime is already in user list`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(service.addAnimeToList(userId, request)).thenThrow(AnimeAlreadyInUserListException())

        assertThrows<AnimeAlreadyInUserListException> { controller.addAnimeToList(userId, request) }

        verify(service, times(1)).addAnimeToList(userId, request)
    }

    @Test
    fun `addMangaToList should return user response when service adds manga to list`() {
        val user = UsersFixture.user()

        val manga = MangasFixture.mangas[0]

        val request = AddMangaToListRequest(manga.id)

        user.mangas.add(manga)

        val expected = user.toResponse()

        `when`(service.addMangaToList(user.id, request)).thenReturn(expected)

        val actual = controller.addMangaToList(user.id, request)

        assertEquals(expected, actual)

        verify(service, times(1)).addMangaToList(user.id, request)
    }

    @Test
    fun `addMangaToList should propagate UserNotFoundException when user does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddMangaToListRequest(UUID.randomUUID())

        `when`(service.addMangaToList(userId, request)).thenThrow(UserNotFoundException())

        assertThrows<UserNotFoundException> { controller.addMangaToList(userId, request) }

        verify(service, times(1)).addMangaToList(userId, request)
    }

    @Test
    fun `addMangaToList should propagate MangaNotFoundException when manga does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddMangaToListRequest(UUID.randomUUID())

        `when`(service.addMangaToList(userId, request)).thenThrow(MangaNotFoundException())

        assertThrows<MangaNotFoundException> { controller.addMangaToList(userId, request) }

        verify(service, times(1)).addMangaToList(userId, request)
    }

    @Test
    fun `addMangaToList should propagate MangaAlreadyInUserListException when manga is already in user list`() {
        val userId = UUID.randomUUID()

        val request = AddMangaToListRequest(UUID.randomUUID())

        `when`(service.addMangaToList(userId, request)).thenThrow(MangaAlreadyInUserListException())

        assertThrows<MangaAlreadyInUserListException> { controller.addMangaToList(userId, request) }

        verify(service, times(1)).addMangaToList(userId, request)
    }

    @Test
    fun `favorite should return user response when service adds anime to favorites`() {
        val user = UsersFixture.user()

        val anime = AnimesFixture.animes[0]

        val request = AddAnimeToListRequest(anime.id)

        user.favoriteAnimes.add(anime)

        val expected = user.toResponse()

        `when`(service.favorite(user.id, request)).thenReturn(expected)

        val actual = controller.favorite(user.id, request)

        assertEquals(expected, actual)

        verify(service, times(1)).favorite(user.id, request)
    }

    @Test
    fun `favorite should propagate UserNotFoundException when user does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(service.favorite(userId, request)).thenThrow(UserNotFoundException())

        assertThrows<UserNotFoundException> { controller.favorite(userId, request) }

        verify(service, times(1)).favorite(userId, request)
    }

    @Test
    fun `favorite should propagate AnimeNotFoundException when anime does not exist`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(service.favorite(userId, request)).thenThrow(AnimeNotFoundException())

        assertThrows<AnimeNotFoundException> { controller.favorite(userId, request) }

        verify(service, times(1)).favorite(userId, request)
    }

    @Test
    fun `favorite should propagate AnimeAlreadyInFavoritesException when anime is already in favorites`() {
        val userId = UUID.randomUUID()

        val request = AddAnimeToListRequest(UUID.randomUUID())

        `when`(service.favorite(userId, request)).thenThrow(AnimeAlreadyInFavoritesException())

        assertThrows<AnimeAlreadyInFavoritesException> { controller.favorite(userId, request) }

        verify(service, times(1)).favorite(userId, request)
    }
}
