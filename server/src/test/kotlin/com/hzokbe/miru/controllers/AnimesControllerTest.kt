package com.hzokbe.miru.controllers

import com.hzokbe.miru.exceptions.EntityNotFoundException
import com.hzokbe.miru.fixtures.AnimesFixture
import com.hzokbe.miru.services.AnimesService
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
import java.util.*
import kotlin.test.Test

@ExtendWith(MockitoExtension::class)
class AnimesControllerTest {
    @Mock
    private lateinit var service: AnimesService

    @InjectMocks
    private lateinit var controller: AnimesController

    private val pageable = PageRequest.of(0, 10)

    @Test
    fun `findAll should return empty page when service returns no animes`() {
        `when`(service.findAll(pageable)).thenReturn(PageImpl(listOf()))

        val response = controller.findAll(pageable)

        assert(response.isEmpty)

        verify(service, times(1)).findAll(pageable)
    }

    @Test
    fun `findAll should return page of AnimeResponse when service returns animes`() {
        val expected = PageImpl(AnimesFixture.animes.map { it.toResponse() })

        `when`(service.findAll(pageable)).thenReturn(expected)

        val actual = controller.findAll(pageable)

        assertEquals(expected, actual)

        verify(service, times(1)).findAll(pageable)
    }

    @Test
    fun `findById should propagate exception when anime does not exist`() {
        val id = UUID.randomUUID()

        `when`(service.findById(id)).thenThrow(EntityNotFoundException("Anime not found."))

        assertThrows<EntityNotFoundException> { controller.findById(id) }

        verify(service, times(1)).findById(id)
    }

    @Test
    fun `findById should return anime response when anime exists`() {
        val anime = AnimesFixture.animes[0]

        val expected = anime.toResponse()

        `when`(service.findById(anime.id)).thenReturn(expected)

        val actual = controller.findById(anime.id)

        assertEquals(expected, actual)

        verify(service, times(1)).findById(anime.id)
    }
}
