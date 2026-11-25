package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.EntityNotFoundException
import com.hzokbe.miru.repositories.MangasRepository
import com.hzokbe.miru.responses.MangaResponse
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.util.*

@Service
class MangasService(private val repository: MangasRepository) {
    fun findAll(pageable: Pageable) = repository.findAll(pageable).map { it.toResponse() }

    fun findById(id: UUID): MangaResponse {
        return repository
            .findById(id)
            .map { it.toResponse() }
            .orElseThrow { EntityNotFoundException("Manga not found.") }
    }
}
