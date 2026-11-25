package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.EntityNotFoundException
import com.hzokbe.miru.fixtures.AnimesFixture
import com.hzokbe.miru.repositories.AnimesRepository
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
import java.util.*
import kotlin.test.assertEquals

@ExtendWith(MockitoExtension::class)
class AnimesServiceTest {
    @Mock
    private lateinit var repository: AnimesRepository

    @InjectMocks
    private lateinit var service: AnimesService

    private val pageable = PageRequest.of(0, 10)

    @Test
    fun `findAll should return empty page content when repository has no animes`() {
        `when`(repository.findAll(pageable)).thenReturn(PageImpl(listOf()))

        assert(service.findAll(pageable).content.isEmpty())

        verify(repository, times(1)).findAll(pageable)
    }

    @Test
    fun `findAll should return page content mapped to AnimeResponse when repository has animes`() {
        `when`(repository.findAll(pageable)).thenReturn(PageImpl(AnimesFixture.animes))

        val actual = service.findAll(pageable).content

        val expected = AnimesFixture.animes.map { it.toResponse() }

        assertEquals(expected, actual)

        verify(repository, times(1)).findAll(pageable)
    }

    @Test
    fun `findById should return throw EntityNotFoundException when anime does not exist`() {
        val id = UUID.randomUUID()

        `when`(repository.findById(id)).thenReturn(Optional.empty())

        val exception = assertThrows<EntityNotFoundException> { service.findById(id) }

        assertEquals("Anime not found.", exception.message)

        verify(repository, times(1)).findById(id)
    }

    @Test
    fun `findById should return anime mapped to AnimeResponse when anime exists`() {
        val anime = AnimesFixture.animes[0]

        `when`(repository.findById(anime.id)).thenReturn(Optional.of(anime))

        val expected = anime.toResponse()

        assertEquals(expected, service.findById(anime.id))

        verify(repository, times(1)).findById(anime.id)
    }
}
