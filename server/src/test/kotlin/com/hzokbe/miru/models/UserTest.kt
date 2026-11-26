package com.hzokbe.miru.models

import com.hzokbe.miru.enums.UserRole
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class UserTest {
    private val username = "miru"

    private val email = "hzokbe@miru.com"

    private val passwordHash = $$"$2a$12$jUwfJsW0AVcWR6btpFoyRuochF./TmmSt66Srk5g0vMowkpP6f3wS"

    @Test
    fun `new should create user when all fields are valid`() {
        val user = User.new(username, email, passwordHash)

        assertAll(
            { assertNotNull(user.id) },
            { assertEquals(username, user.username) },
            { assertEquals(email, user.email) },
            { assertEquals(passwordHash, user.passwordHash) },
            { assertEquals(UserRole.USER, user.role) }
        )
    }

    @Test
    fun `new should throw IllegalArgumentException when username is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            User.new("", email, passwordHash)
        }

        assertEquals("Username cannot be blank.", exception.message)
    }

    @Test
    fun `new should throw IllegalArgumentException when email is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            User.new(username, "", passwordHash)
        }

        assertEquals("E-mail cannot be blank.", exception.message)
    }

    @Test
    fun `new should throw IllegalArgumentException when email is invalid`() {
        val exception = assertThrows<IllegalArgumentException> {
            User.new(username, "invalid-email", passwordHash)
        }

        assertEquals("Email cannot be valid.", exception.message)
    }

    @Test
    fun `new should throw IllegalArgumentException when passwordHash is blank`() {
        val exception = assertThrows<IllegalArgumentException> {
            User.new(username, email, "")
        }

        assertEquals("Password hash cannot be blank.", exception.message)
    }

    @Test
    fun `toResponse should map id and username to UserResponse`() {
        val user = User.new(username, email, passwordHash)

        val response = user.toResponse()

        assertAll(
            { assertEquals(user.id, response.id) },
            { assertEquals(user.username, response.username) }
        )
    }
}
