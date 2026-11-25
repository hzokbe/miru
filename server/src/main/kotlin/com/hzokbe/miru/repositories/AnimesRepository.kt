package com.hzokbe.miru.repositories

import com.hzokbe.miru.models.Anime
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface AnimesRepository : JpaRepository<Anime, UUID>
