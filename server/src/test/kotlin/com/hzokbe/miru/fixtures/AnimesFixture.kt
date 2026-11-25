package com.hzokbe.miru.fixtures

import com.hzokbe.miru.enums.AnimeStatus
import com.hzokbe.miru.enums.AnimeType
import com.hzokbe.miru.models.Anime
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

object AnimesFixture {
    val animes =
        listOf(
            UUID.randomUUID().let { id ->
                Anime(
                    id = id,
                    title = "Kaguya-sama wa Kokurasetai: Tensai-tachi no Renai Zunousen",
                    japaneseTitle = "かぐや様は告らせたい～天才たちの恋愛頭脳戦～",
                    synopsis = "Kaguya Shinomiya and Miyuki Shirogane lead the student council of the elite Shuchiin Academy, and each secretly has feelings for the other. Too proud to confess first, they scheme, bluff and analyze every small gesture, turning ordinary school moments into elaborate psychological duels where the first to admit their love is the loser.",
                    score = BigDecimal.valueOf(8.40),
                    type = AnimeType.TV,
                    episodes = 12,
                    status = AnimeStatus.FINISHED_AIRING,
                    airedFrom = LocalDate.of(2019, 1, 12),
                    airedTo = LocalDate.of(2019, 3, 30),
                    imageSource = "/animes/$id.jpg"
                )
            }
        )
}
