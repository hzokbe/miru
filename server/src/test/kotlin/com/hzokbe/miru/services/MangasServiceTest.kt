package com.hzokbe.miru.services

import com.hzokbe.miru.fixtures.MangasFixture
import com.hzokbe.miru.repositories.MangasRepository
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
import kotlin.test.assertEquals

@ExtendWith(MockitoExtension::class)
class MangasServiceTest {
    @Mock
    private lateinit var repository: MangasRepository

    @InjectMocks
    private lateinit var service: MangasService

    private val pageable = PageRequest.of(0, 10)

    @Test
    fun `findAll should return empty page content when repository has no mangas`() {
        `when`(repository.findAll(pageable)).thenReturn(PageImpl(listOf()))

        assert(service.findAll(pageable).content.isEmpty())

        verify(repository, times(1)).findAll(pageable)
    }

    @Test
    fun `findAll should return page content mapped to MangaResponse when repository has mangas`() {
        `when`(repository.findAll(pageable)).thenReturn(PageImpl(MangasFixture.mangas))

        val actual = service.findAll(pageable).content

        val expected = MangasFixture.mangas.map { it.toResponse() }

        assertEquals(expected, actual)

        verify(repository, times(1)).findAll(pageable)
    }
}
