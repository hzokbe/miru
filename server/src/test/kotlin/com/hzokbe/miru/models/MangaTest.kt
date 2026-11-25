package com.hzokbe.miru.models

import com.hzokbe.miru.fixtures.MangasFixture
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.api.assertThrows
import java.math.BigDecimal
import kotlin.test.assertEquals

class MangaTest {
    private val expected = MangasFixture.mangas[0]

    @Test
    fun `constructor should create manga when all fields are valid`() {
        val manga = Manga(
            id = expected.id,
            title = expected.title,
            japaneseTitle = expected.japaneseTitle,
            synopsis = expected.synopsis,
            score = expected.score,
            chapters = expected.chapters,
            volumes = expected.volumes,
            status = expected.status,
            publishedFrom = expected.publishedFrom,
            publishedTo = expected.publishedTo,
            imageSource = expected.imageSource
        )

        assertAll(
            { assertEquals(expected.id, manga.id) },
            { assertEquals(expected.title, manga.title) },
            { assertEquals(expected.japaneseTitle, manga.japaneseTitle) },
            { assertEquals(expected.synopsis, manga.synopsis) },
            { assertEquals(expected.score, manga.score) },
            { assertEquals(expected.chapters, manga.chapters) },
            { assertEquals(expected.volumes, manga.volumes) },
            { assertEquals(expected.status, manga.status) },
            { assertEquals(expected.publishedFrom, manga.publishedFrom) },
            { assertEquals(expected.publishedTo, manga.publishedTo) },
            { assertEquals(expected.imageSource, manga.imageSource) }
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when title is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = "",
                status = expected.status,
            )
        }

        assertEquals("Manga 'title' must not be blank", exception.message)
    }

    @Test
    fun `constructor should throw IllegalArgumentException when synopsis is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = expected.title,
                synopsis = "",
                status = expected.status,
            )
        }

        assertEquals(
            "Manga 'synopsis' must not be blank when provided; use 'null' to omit it",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when japaneseTitle is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = expected.title,
                japaneseTitle = "",
                status = expected.status,
            )
        }

        assertEquals(
            "Manga 'japaneseTitle' must not be blank when provided; use 'null' to omit it",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when score is negative`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = expected.title,
                score = BigDecimal.valueOf(-1),
                status = expected.status,
            )
        }

        assertEquals(
            "Manga 'score' must be greater than or equal to '0', but was '-1'",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when chapters is negative`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = expected.title,
                chapters = -1,
                status = expected.status,
            )
        }

        assertEquals(
            "Manga 'chapters' must be greater than or equal to '0', but was '-1'",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when volumes is negative`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = expected.title,
                volumes = -1,
                status = expected.status,
            )
        }

        assertEquals(
            "Manga 'volumes' must be greater than or equal to '0', but was '-1'",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when publishedTo is before publishedFrom`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = expected.title,
                status = expected.status,
                publishedFrom = expected.publishedTo,
                publishedTo = expected.publishedFrom,
            )
        }

        assertEquals("Manga 'publishedTo' must not be before 'publishedFrom'", exception.message)
    }

    @Test
    fun `constructor should throw IllegalArgumentException when imageSource is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Manga(
                id = expected.id,
                title = expected.title,
                status = expected.status,
                imageSource = "",
            )
        }

        assertEquals(
            "Manga 'imageSource' must not be blank when provided; use 'null' to omit it",
            exception.message
        )
    }
}
