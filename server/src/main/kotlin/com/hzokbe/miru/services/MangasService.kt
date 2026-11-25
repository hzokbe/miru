package com.hzokbe.miru.services

import com.hzokbe.miru.repositories.MangasRepository
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class MangasService(private val repository: MangasRepository) {
    fun findAll(pageable: Pageable) = repository.findAll(pageable).map { it.toResponse() }
}
