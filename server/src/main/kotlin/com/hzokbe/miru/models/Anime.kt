package com.hzokbe.miru.models

import com.hzokbe.miru.enums.AnimeStatus
import com.hzokbe.miru.enums.AnimeType
import com.hzokbe.miru.responses.AnimeResponse
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

@Table(name = "animes")
@Entity
class Anime(
    @Id
    var id: UUID,
    @Column(columnDefinition = "VARCHAR(256)", nullable = false, unique = true)
    var title: String,
    @Column(columnDefinition = "VARCHAR(256)", unique = true)
    var japaneseTitle: String? = null,
    @Column(columnDefinition = "TEXT")
    var synopsis: String? = null,
    @Column(columnDefinition = "DECIMAL(4,2)")
    var score: BigDecimal? = null,
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    var type: AnimeType,
    var episodes: Int? = null,
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    var status: AnimeStatus,
    var airedFrom: LocalDate? = null,
    var airedTo: LocalDate? = null,
    @Column(columnDefinition = "VARCHAR(256)")
    var imageSource: String? = null,
) {
    init {
        require(title.isNotBlank()) {
            "Anime 'title' must not be blank"
        }

        japaneseTitle?.let {
            require(it.isNotBlank()) {
                "Anime 'japaneseTitle' must not be blank when provided; use 'null' to omit it"
            }
        }

        synopsis?.let {
            require(it.isNotBlank()) {
                "Anime 'synopsis' must not be blank when provided; use 'null' to omit it"
            }
        }

        score?.let {
            require(it >= BigDecimal.ZERO) {
                "Anime 'score' must be greater than or equal to '0', but was '$it'"
            }
        }

        episodes?.let {
            require(it >= 0) {
                "Anime 'episodes' must be greater than or equal to '0', but was '$it'"
            }
        }

        airedFrom?.let { from ->
            airedTo?.let { to ->
                require(!to.isBefore(from)) {
                    "Anime 'airedTo' must not be before 'airedFrom'"
                }
            }
        }

        imageSource?.let {
            require(it.isNotBlank()) {
                "Anime 'imageSource' must not be blank when provided; use 'null' to omit it"
            }
        }
    }

    fun toResponse() = AnimeResponse(
        id = id,
        title = title,
        japaneseTitle = japaneseTitle,
        synopsis = synopsis,
        score = score,
        type = type,
        episodes = episodes,
        status = status,
        airedFrom = airedFrom,
        airedTo = airedTo,
        imageSource = imageSource,
    )
}
