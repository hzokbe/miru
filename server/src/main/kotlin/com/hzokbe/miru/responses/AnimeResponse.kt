package com.hzokbe.miru.responses

import com.hzokbe.miru.enums.AnimeStatus
import com.hzokbe.miru.enums.AnimeType
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

data class AnimeResponse(
    val id: UUID,
    val title: String,
    val japaneseTitle: String?,
    val synopsis: String?,
    val score: BigDecimal?,
    val type: AnimeType,
    val episodes: Int?,
    val status: AnimeStatus,
    val airedFrom: LocalDate?,
    val airedTo: LocalDate?,
    val imageSource: String?,
)
