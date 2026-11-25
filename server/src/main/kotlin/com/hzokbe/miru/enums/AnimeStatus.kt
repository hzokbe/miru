package com.hzokbe.miru.enums

import com.fasterxml.jackson.annotation.JsonValue

enum class AnimeStatus(@get:JsonValue val label: String) {
    CURRENTLY_AIRING("Currently Airing"),
    FINISHED_AIRING("Finished Airing"),
    NOT_YET_AIRED("Not Yet Aired")
}
