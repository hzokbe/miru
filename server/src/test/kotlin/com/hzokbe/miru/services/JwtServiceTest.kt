package com.hzokbe.miru.services

import com.hzokbe.miru.properties.JwtProperties
import io.jsonwebtoken.ExpiredJwtException
import io.jsonwebtoken.IncorrectClaimException
import io.jsonwebtoken.JwtException
import io.jsonwebtoken.MalformedJwtException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.Duration
import java.util.*
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull

class JwtServiceTest {
    private val secret = Base64.getEncoder().encodeToString(ByteArray(32) { 1 })

    private val otherSecret = Base64.getEncoder().encodeToString(ByteArray(32) { 2 })

    private fun serviceOf(
        secret: String = this.secret,
        issuer: String = "miru",
        expiration: Duration = Duration.ofHours(1)
    ) = JwtService(JwtProperties(secret = secret, issuer = issuer, expiration = expiration))

    private val service = serviceOf()

    @Test
    fun `generate should create token whose subject is the username`() {
        val token = service.generate("miru", listOf("USER"))

        assertEquals("miru", service.parse(token).subject)
    }

    @Test
    fun `generate should include roles claim in token`() {
        val token = service.generate("miru", listOf("USER", "ADMIN"))

        assertEquals(listOf("USER", "ADMIN"), service.parse(token)["roles"])
    }

    @Test
    fun `generate should include issuer, issuedAt, expiration and id in token`() {
        val claims = service.parse(service.generate("miru", listOf("USER")))

        assertEquals("miru", claims.issuer)

        assertNotNull(claims.issuedAt)

        assertNotNull(claims.expiration)

        assertNotNull(claims.id)
    }

    @Test
    fun `generate should create tokens with different ids`() {
        val first = service.parse(service.generate("miru", listOf("USER")))

        val second = service.parse(service.generate("miru", listOf("USER")))

        assertNotEquals(first.id, second.id)
    }

    @Test
    fun `parse should throw ExpiredJwtException when token is expired`() {
        val token = serviceOf(expiration = Duration.ofSeconds(-1)).generate("miru", listOf("USER"))

        assertThrows<ExpiredJwtException> { service.parse(token) }
    }

    @Test
    fun `parse should throw JwtException when token was signed with another key`() {
        val token = serviceOf(secret = otherSecret).generate("miru", listOf("USER"))

        assertThrows<JwtException> { service.parse(token) }
    }

    @Test
    fun `parse should throw IncorrectClaimException when issuer does not match`() {
        val token = serviceOf(issuer = "other").generate("miru", listOf("USER"))

        assertThrows<IncorrectClaimException> { service.parse(token) }
    }

    @Test
    fun `parse should throw JwtException when token signature was tampered`() {
        val token = service.generate("miru", listOf("USER"))

        val tampered = token.dropLast(2) + if (token.endsWith("AA")) "BB" else "AA"

        assertThrows<JwtException> { service.parse(tampered) }
    }

    @Test
    fun `parse should throw MalformedJwtException when token is malformed`() {
        assertThrows<MalformedJwtException> { service.parse("not-a-jwt") }
    }
}
