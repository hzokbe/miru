package com.hzokbe.miru.controllers

import com.hzokbe.miru.exceptions.EntityNotFoundException
import com.hzokbe.miru.fixtures.MangasFixture
import com.hzokbe.miru.services.MangasService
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
class MangasControllerTest {
    @Mock
    private lateinit var service: MangasService

    @InjectMocks
    private lateinit var controller: MangasController

    private val pageable = PageRequest.of(0, 10)

    @Test
    fun `findAll should return empty page when service returns no mangas`() {
        `when`(service.findAll(pageable)).thenReturn(PageImpl(listOf()))

        val response = controller.findAll(pageable)

        assert(response.isEmpty())

        verify(service, times(1)).findAll(pageable)
    }

    @Test
    fun `findAll should return page of MangaResponse when service returns mangas`() {
        val expected = PageImpl(MangasFixture.mangas.map { it.toResponse() })

        `when`(service.findAll(pageable)).thenReturn(expected)

        val actual = controller.findAll(pageable)

        assertEquals(expected, actual)

        verify(service, times(1)).findAll(pageable)
    }

    @Test
    fun `findById shouldpropagate exception when manga does not exist`() {
        val id = UUID.randomUUID()

        `when`(service.findById(id)).thenThrow(EntityNotFoundException("Manga not found."))

        assertThrows<EntityNotFoundException> { controller.findById(id) }

        verify(service, times(1)).findById(id)
    }

    @Test
    fun `findById should return manga response when anime exists`() {
        val mangas = MangasFixture.mangas[0]

        val expected = mangas.toResponse()

        `when`(service.findById(mangas.id)).thenReturn(expected)

        val actual = controller.findById(mangas.id)

        assertEquals(expected, actual)

        verify(service, times(1)).findById(mangas.id)
    }
}
