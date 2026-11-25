package com.hzokbe.miru.repositories

import com.hzokbe.miru.models.Manga
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface MangasRepository : JpaRepository<Manga, UUID>
