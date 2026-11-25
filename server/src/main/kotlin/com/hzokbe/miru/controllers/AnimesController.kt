package com.hzokbe.miru.controllers

import com.hzokbe.miru.services.AnimesService
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.web.PageableDefault
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.*

@RestController
@RequestMapping("animes")
class AnimesController(private val service: AnimesService) {
    @GetMapping
    fun findAll(
        @PageableDefault(size = 10, sort = ["score"], direction = Sort.Direction.DESC)
        pageable: Pageable
    ) = service.findAll(pageable)

    @GetMapping("/{id}")
    fun findById(@PathVariable id: UUID) = service.findById(id)
}
