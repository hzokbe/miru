package com.hzokbe.miru.fixtures

import com.hzokbe.miru.models.User

object UsersFixture {
    fun user() = User.new(
        username = "miru",
        email = "hzokbe@miru.com",
        passwordHash = "hzokbe",
        animes = mutableSetOf(),
        favoriteAnimes = mutableSetOf()
    )
}
