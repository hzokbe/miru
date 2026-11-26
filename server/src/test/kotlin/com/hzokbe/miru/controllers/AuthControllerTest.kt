package com.hzokbe.miru.controllers

import com.hzokbe.miru.models.User
import com.hzokbe.miru.requests.SignInRequest
import com.hzokbe.miru.requests.SignUpRequest
import com.hzokbe.miru.services.AuthService
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import kotlin.test.Test

@ExtendWith(MockitoExtension::class)
class AuthControllerTest {
    @Mock
    private lateinit var service: AuthService

    @InjectMocks
    private lateinit var controller: AuthController

    private val user =
        User.new("miru", "hzokbe@miru.com", $$"$2a$12$jUwfJsW0AVcWR6btpFoyRuochF./TmmSt66Srk5g0vMowkpP6f3wS")

    @Test
    fun `signUp should return UserResponse when service signs up user`() {
        val request = SignUpRequest(username = "miru", email = "hzokbe@miru.com", password = "password123")

        val expected = user.toResponse()

        `when`(service.signUp(request)).thenReturn(expected)

        assertEquals(expected, controller.signUp(request))

        verify(service, times(1)).signUp(request)
    }

    @Test
    fun `signIn should return ok response with jwt cookie when credentials are valid`() {
        val request = SignInRequest(username = "miru", password = "password123")

        `when`(service.signIn(request)).thenReturn("token")

        val response = controller.signIn(request)

        val cookie = response.headers.getFirst(HttpHeaders.SET_COOKIE)!!

        assertEquals(HttpStatus.OK, response.statusCode)

        assertTrue(cookie.contains("jwt=token"))

        assertTrue(cookie.contains("HttpOnly"))

        assertTrue(cookie.contains("Path=/"))

        assertTrue(cookie.contains("Max-Age=3600"))

        assertTrue(cookie.contains("SameSite=strict"))

        verify(service, times(1)).signIn(request)
    }

    @Test
    fun `me should return forbidden response when service returns no user`() {
        `when`(service.me()).thenReturn(null)

        val response = controller.me()

        assertEquals(HttpStatus.FORBIDDEN, response.statusCode)

        assertNull(response.body)

        verify(service, times(1)).me()
    }

    @Test
    fun `me should return ok response with UserResponse when service returns user`() {
        val expected = user.toResponse()

        `when`(service.me()).thenReturn(expected)

        val response = controller.me()

        assertEquals(HttpStatus.OK, response.statusCode)

        assertEquals(expected, response.body)

        verify(service, times(1)).me()
    }

    @Test
    fun `signOut should return ok response with expired jwt cookie`() {
        val response = controller.signOut()

        val cookie = response.headers.getFirst(HttpHeaders.SET_COOKIE)!!

        assertEquals(HttpStatus.OK, response.statusCode)

        assertTrue(cookie.contains("jwt=;"))

        assertTrue(cookie.contains("HttpOnly"))

        assertTrue(cookie.contains("Path=/"))

        assertTrue(cookie.contains("Max-Age=0"))

        assertTrue(cookie.contains("SameSite=strict"))

        verifyNoInteractions(service)
    }
}
