package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.EntityNotFoundException
import com.hzokbe.miru.repositories.AnimesRepository
import com.hzokbe.miru.responses.AnimeResponse
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.util.*

@Service
class AnimesService(private val repository: AnimesRepository) {
    fun findAll(pageable: Pageable) = repository.findAll(pageable).map { it.toResponse() }

    fun findById(id: UUID): AnimeResponse {
        return repository
            .findById(id)
            .map { it.toResponse() }
            .orElseThrow { EntityNotFoundException("Anime not found.") }
    }
}
