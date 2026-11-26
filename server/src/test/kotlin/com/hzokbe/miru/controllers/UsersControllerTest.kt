package com.hzokbe.miru.controllers

import com.hzokbe.miru.exceptions.AnimeAlreadyInUserListException
import com.hzokbe.miru.exceptions.AnimeNotFoundException
import com.hzokbe.miru.exceptions.UserNotFoundException
import com.hzokbe.miru.fixtures.AnimesFixture
import com.hzokbe.miru.fixtures.UsersFixture
import com.hzokbe.miru.requests.AddAnimeToListRequest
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
}
