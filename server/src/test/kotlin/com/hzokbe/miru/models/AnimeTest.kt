package com.hzokbe.miru.models

import com.hzokbe.miru.fixtures.AnimesFixture
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.api.assertThrows
import java.math.BigDecimal
import kotlin.test.assertEquals

class AnimeTest {
    private val expected = AnimesFixture.animes[0]

    @Test
    fun `constructor should create anime when all fields are valid`() {
        val anime = Anime(
            id = expected.id,
            title = expected.title,
            japaneseTitle = expected.japaneseTitle,
            synopsis = expected.synopsis,
            score = expected.score,
            type = expected.type,
            episodes = expected.episodes,
            status = expected.status,
            airedFrom = expected.airedFrom,
            airedTo = expected.airedTo,
            imageSource = expected.imageSource
        )

        assertAll(
            { assertEquals(expected.id, anime.id) },
            { assertEquals(expected.title, anime.title) },
            { assertEquals(expected.japaneseTitle, anime.japaneseTitle) },
            { assertEquals(expected.synopsis, anime.synopsis) },
            { assertEquals(expected.score, anime.score) },
            { assertEquals(expected.type, anime.type) },
            { assertEquals(expected.episodes, anime.episodes) },
            { assertEquals(expected.status, anime.status) },
            { assertEquals(expected.airedFrom, anime.airedFrom) },
            { assertEquals(expected.airedTo, anime.airedTo) },
            { assertEquals(expected.imageSource, anime.imageSource) }
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when title is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Anime(
                id = expected.id,
                title = "",
                type = expected.type,
                status = expected.status,
            )
        }

        assertEquals("Anime 'title' must not be blank", exception.message)
    }

    @Test
    fun `constructor should throw IllegalArgumentException when japaneseTitle is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Anime(
                id = expected.id,
                title = expected.title,
                japaneseTitle = "",
                type = expected.type,
                status = expected.status,
            )
        }

        assertEquals(
            "Anime 'japaneseTitle' must not be blank when provided; use 'null' to omit it",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when synopsis is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Anime(
                id = expected.id,
                title = expected.title,
                synopsis = "",
                type = expected.type,
                status = expected.status,
            )
        }

        assertEquals(
            "Anime 'synopsis' must not be blank when provided; use 'null' to omit it",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when score is negative`() {
        val exception = assertThrows<IllegalArgumentException> {
            Anime(
                id = expected.id,
                title = expected.title,
                score = BigDecimal.valueOf(-1),
                type = expected.type,
                status = expected.status,
            )
        }

        assertEquals(
            "Anime 'score' must be greater than or equal to '0', but was '-1'",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when episodes is negative`() {
        val exception = assertThrows<IllegalArgumentException> {
            Anime(
                id = expected.id,
                title = expected.title,
                type = expected.type,
                episodes = -1,
                status = expected.status,
            )
        }

        assertEquals(
            "Anime 'episodes' must be greater than or equal to '0', but was '-1'",
            exception.message
        )
    }

    @Test
    fun `constructor should throw IllegalArgumentException when airedTo is before airedFrom`() {
        val exception = assertThrows<IllegalArgumentException> {
            Anime(
                id = expected.id,
                title = expected.title,
                type = expected.type,
                status = expected.status,
                airedFrom = expected.airedTo,
                airedTo = expected.airedFrom,
            )
        }

        assertEquals("Anime 'airedTo' must not be before 'airedFrom'", exception.message)
    }

    @Test
    fun `constructor should throw IllegalArgumentException when imageSource is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            Anime(
                id = expected.id,
                title = expected.title,
                type = expected.type,
                status = expected.status,
                imageSource = "",
            )
        }

        assertEquals(
            "Anime 'imageSource' must not be blank when provided; use 'null' to omit it",
            exception.message
        )
    }
}
