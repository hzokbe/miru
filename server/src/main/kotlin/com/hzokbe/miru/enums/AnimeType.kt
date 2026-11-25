package com.hzokbe.miru.enums

import com.fasterxml.jackson.annotation.JsonValue

enum class AnimeType(@get:JsonValue val label: String) {
    CM("CM"),
    MOVIE("Movie"),
    MUSIC("Music"),
    ONA("ONA"),
    OVA("OVA"),
    PV("PV"),
    SPECIAL("Special"),
    TV("TV"),
    TV_SPECIAL("TV Special")
}
