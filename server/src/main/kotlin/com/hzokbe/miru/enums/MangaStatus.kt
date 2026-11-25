package com.hzokbe.miru.enums

import com.fasterxml.jackson.annotation.JsonValue

enum class MangaStatus(@get:JsonValue val label: String) {
    DISCONTINUED("Discontinued"),
    FINISHED("Finished"),
    NOT_YET_PUBLISHED("Not Yet Published"),
    ON_HIATUS("On Hiatus"),
    PUBLISHING("Publishing")
}
