package com.hzokbe.miru.services

import com.hzokbe.miru.repositories.AnimesRepository
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class AnimesService(private val repository: AnimesRepository) {
    fun findAll(pageable: Pageable) = repository.findAll(pageable).map { it.toResponse() }
}
