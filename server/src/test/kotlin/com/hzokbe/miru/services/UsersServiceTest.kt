package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.AnimeAlreadyInUserListException
import com.hzokbe.miru.exceptions.AnimeNotFoundException
import com.hzokbe.miru.exceptions.UserNotFoundException
import com.hzokbe.miru.fixtures.AnimesFixture
import com.hzokbe.miru.fixtures.UsersFixture
import com.hzokbe.miru.repositories.AnimesRepository
import com.hzokbe.miru.repositories.UserRepository
import com.hzokbe.miru.requests.AddAnimeToListRequest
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
}
