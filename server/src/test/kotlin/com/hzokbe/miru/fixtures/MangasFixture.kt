package com.hzokbe.miru.fixtures

import com.hzokbe.miru.enums.MangaStatus
import com.hzokbe.miru.models.Manga
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

object MangasFixture {
    val mangas =
        listOf(
            UUID.randomUUID().let { id ->
                Manga(
                    id = id,
                    title = "Kaguya-sama wa Kokurasetai: Tensai-tachi no Renai Zunousen",
                    japaneseTitle = "かぐや様は告らせたい～天才たちの恋愛頭脳戦～",
                    synopsis =
                        "At an elite academy for the gifted, the two top students of the student council, the poised vice president from a wealthy family and the hardworking president, are secretly attracted to each other. Too proud to confess first, since doing so would mean admitting defeat, both scheme and bluff in elaborate mind games, each hoping the other will give in. As the school year goes on, their absurd tactics, misunderstandings and the colorful people around them keep turning simple everyday situations into full-scale psychological warfare, while their real feelings grow harder to hide.",
                    score = BigDecimal.valueOf(8.88),
                    chapters = 281,
                    volumes = 28,
                    status = MangaStatus.FINISHED,
                    publishedFrom = LocalDate.of(2015, 5, 19),
                    publishedTo = LocalDate.of(2022, 11, 2),
                    imageSource = "/mangas/$id.jpg"
                )
            }
        )
}
