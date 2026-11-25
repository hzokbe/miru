package com.hzokbe.miru.controllers

import com.hzokbe.miru.fixtures.MangasFixture
import com.hzokbe.miru.services.MangasService
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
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
        val expected = PageImpl(MangasFixture.mangas.map { it.toResponse()})

        `when`(service.findAll(pageable)).thenReturn(expected)

        val actual = controller.findAll(pageable)

        assertEquals(expected, actual)

        verify(service, times(1)).findAll(pageable)
    }
}
