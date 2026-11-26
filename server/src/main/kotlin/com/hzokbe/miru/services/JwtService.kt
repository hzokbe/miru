package com.hzokbe.miru.services

import com.hzokbe.miru.properties.JwtProperties
import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Service
import java.time.Instant
import java.util.*

@Service
class JwtService(private val properties: JwtProperties) {
    private val key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(properties.secret))

    private val parser = Jwts.parser().verifyWith(key).requireIssuer(properties.issuer).build()

    fun generate(username: String, roles: List<String>): String {
        val now = Instant.now()

        return Jwts
            .builder()
            .subject(username)
            .claim("roles", roles)
            .issuer(properties.issuer)
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plus(properties.expiration)))
            .id(UUID.randomUUID().toString())
            .signWith(key)
            .compact()
    }

    fun parse(token: String): Claims = parser.parseSignedClaims(token).payload

    fun rolesOf(claims: Claims): List<String> =
        (claims["roles"] as? List<*>)?.filterIsInstance<String>() ?: emptyList()
}
