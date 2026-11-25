package com.hzokbe.miru.models

import com.hzokbe.miru.enums.MangaStatus
import com.hzokbe.miru.responses.MangaResponse
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

@Table(name = "mangas")
@Entity
class Manga(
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
    var chapters: Int? = null,
    var volumes: Int? = null,
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    var status: MangaStatus,
    var publishedFrom: LocalDate? = null,
    var publishedTo: LocalDate? = null,
    @Column(columnDefinition = "VARCHAR(256)")
    var imageSource: String? = null,
) {
    init {
        require(title.isNotBlank()) {
            "Manga 'title' must not be blank"
        }

        japaneseTitle?.let {
            require(it.isNotBlank()) {
                "Manga 'japaneseTitle' must not be blank when provided; use 'null' to omit it"
            }
        }

        synopsis?.let {
            require(it.isNotBlank()) {
                "Manga 'synopsis' must not be blank when provided; use 'null' to omit it"
            }
        }

        score?.let {
            require(it >= BigDecimal.ZERO) {
                "Manga 'score' must be greater than or equal to '0', but was '$it'"
            }
        }

        chapters?.let {
            require(it >= 0) {
                "Manga 'chapters' must be greater than or equal to '0', but was '$it'"
            }
        }

        volumes?.let {
            require(it >= 0) {
                "Manga 'volumes' must be greater than or equal to '0', but was '$it'"
            }
        }

        publishedFrom?.let { from ->
            publishedTo?.let { to ->
                require(!to.isBefore(from)) {
                    "Manga 'publishedTo' must not be before 'publishedFrom'"
                }
            }
        }

        imageSource?.let {
            require(it.isNotBlank()) {
                "Manga 'imageSource' must not be blank when provided; use 'null' to omit it"
            }
        }
    }

    fun toResponse() = MangaResponse(
        id = id,
        title = title,
        japaneseTitle = japaneseTitle,
        synopsis = synopsis,
        score = score,
        chapters = chapters,
        volumes = volumes,
        status = status,
        publishedFrom = publishedFrom,
        publishedTo = publishedTo,
        imageSource = imageSource,
    )
}
