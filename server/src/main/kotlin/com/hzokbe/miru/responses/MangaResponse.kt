package com.hzokbe.miru.responses

import com.hzokbe.miru.enums.MangaStatus
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

data class MangaResponse(
    val id: UUID,
    val title: String,
    val japaneseTitle: String?,
    val synopsis: String?,
    val score: BigDecimal?,
    val chapters: Int?,
    val volumes: Int?,
    val status: MangaStatus,
    val publishedFrom: LocalDate?,
    val publishedTo: LocalDate?,
    val imageSource: String?,
)
