package com.hzokbe.miru.properties

import org.springframework.boot.context.properties.ConfigurationProperties
import java.time.Duration

@ConfigurationProperties(prefix = "jwt")
data class JwtProperties(
    val secret: String,
    val issuer: String = "miru",
    val expiration: Duration = Duration.ofMinutes(15),
)
