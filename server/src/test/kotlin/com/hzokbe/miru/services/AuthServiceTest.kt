package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.EmailAlreadyInUseException
import com.hzokbe.miru.exceptions.InvalidUsernameOrPasswordException
import com.hzokbe.miru.exceptions.UserNotFoundException
import com.hzokbe.miru.exceptions.UsernameAlreadyInUseException
import com.hzokbe.miru.models.User
import com.hzokbe.miru.repositories.UserRepository
import com.hzokbe.miru.requests.SignInRequest
import com.hzokbe.miru.requests.SignUpRequest
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNull
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import java.util.*
import kotlin.test.assertEquals

@ExtendWith(MockitoExtension::class)
class AuthServiceTest {
    @Mock
    private lateinit var repository: UserRepository

    @Mock
    private lateinit var passwordEncoder: PasswordEncoder

    @Mock
    private lateinit var jwtService: JwtService

    @InjectMocks
    private lateinit var service: AuthService

    private val user =
        User.new("miru", "hzokbe@miru.com", $$"$2a$12$jUwfJsW0AVcWR6btpFoyRuochF./TmmSt66Srk5g0vMowkpP6f3wS")

    @AfterEach
    fun tearDown() {
        SecurityContextHolder.clearContext()
    }

    @Test
    fun `signUp should throw IllegalArgumentException when password is blank`() {
        val request = SignUpRequest(username = "miru", email = "hzokbe@miru.com", password = "        ")

        assertThrows<IllegalArgumentException> { service.signUp(request) }

        verify(repository, never()).save(any(User::class.java))
    }

    @Test
    fun `signUp should throw IllegalArgumentException when password is shorter than 8 characters`() {
        val request = SignUpRequest(username = "miru", email = "hzokbe@miru.com", password = "short")

        assertThrows<IllegalArgumentException> { service.signUp(request) }

        verify(repository, never()).save(any(User::class.java))
    }

    @Test
    fun `signUp should throw UsernameAlreadyInUseException when username already exists`() {
        val request = SignUpRequest(username = "miru", email = "hzokbe@miru.com", password = "password123")

        `when`(repository.existsByUsername("miru")).thenReturn(true)

        assertThrows<UsernameAlreadyInUseException> { service.signUp(request) }

        verify(repository, times(1)).existsByUsername("miru")

        verify(repository, never()).save(any(User::class.java))
    }

    @Test
    fun `signUp should throw EmailAlreadyInUseException when username already exists`() {
        val request = SignUpRequest(username = "miru", email = "hzokbe@miru.com", password = "password123")

        `when`(repository.existsByUsername("miru")).thenReturn(false)

        `when`(repository.existsByEmail("hzokbe@miru.com")).thenReturn(true)

        assertThrows<EmailAlreadyInUseException> { service.signUp(request) }

        verify(repository, times(1)).existsByUsername("miru")

        verify(repository, times(1)).existsByEmail("hzokbe@miru.com")

        verify(repository, never()).save(any(User::class.java))
    }

    @Test
    fun `signUp should save user with encoded password and return UserResponse when request is valid`() {
        val request = SignUpRequest(username = "miru", email = "hzokbe@miru.com", password = "password123")

        `when`(repository.existsByUsername("miru")).thenReturn(false)

        `when`(passwordEncoder.encode("password123")).thenReturn($$"$2a$12$jUwfJsW0AVcWR6btpFoyRuochF./TmmSt66Srk5g0vMowkpP6f3wS")

        `when`(repository.save(any(User::class.java))).thenAnswer { it.arguments[0] }

        val actual = service.signUp(request)

        assertEquals("miru", actual.username)

        verify(passwordEncoder, times(1)).encode("password123")

        verify(repository, times(1)).save(any(User::class.java))
    }

    @Test
    fun `signIn should throw UserNotFoundException when user does not exist`() {
        val request = SignInRequest(username = "miru", password = "password123")

        `when`(repository.findByUsername("miru")).thenReturn(Optional.empty())

        assertThrows<UserNotFoundException> { service.signIn(request) }

        verify(repository, times(1)).findByUsername("miru")

        verifyNoInteractions(jwtService)
    }

    @Test
    fun `signIn should throw InvalidUsernameOrPasswordException when password does not match`() {
        val request = SignInRequest(username = "miru", password = "wrong-password")

        `when`(repository.findByUsername("miru")).thenReturn(Optional.of(user))

        `when`(passwordEncoder.matches("wrong-password", user.passwordHash)).thenReturn(false)

        assertThrows<InvalidUsernameOrPasswordException> { service.signIn(request) }

        verify(passwordEncoder, times(1)).matches("wrong-password", user.passwordHash)

        verifyNoInteractions(jwtService)
    }

    @Test
    fun `signIn should return generated token when credentials are valid`() {
        val request = SignInRequest(username = "miru", password = "password123")

        `when`(repository.findByUsername("miru")).thenReturn(Optional.of(user))

        `when`(passwordEncoder.matches("password123", user.passwordHash)).thenReturn(true)

        `when`(jwtService.generate(user.username, listOf(user.role.name))).thenReturn("token")

        assertEquals("token", service.signIn(request))

        verify(jwtService, times(1)).generate(user.username, listOf(user.role.name))
    }

    @Test
    fun `me should return null when there is no authentication`() {
        assertNull(service.me())

        verifyNoInteractions(repository)
    }

    @Test
    fun `me should return null when authenticated user does not exist`() {
        SecurityContextHolder.getContext().authentication =
            UsernamePasswordAuthenticationToken("miru", null, emptyList())

        `when`(repository.findByUsername("miru")).thenReturn(Optional.empty())

        assertNull(service.me())

        verify(repository, times(1)).findByUsername("miru")
    }

    @Test
    fun `me should return UserResponse when authenticated user exists`() {
        SecurityContextHolder.getContext().authentication =
            UsernamePasswordAuthenticationToken("miru", null, emptyList())

        `when`(repository.findByUsername("miru")).thenReturn(Optional.of(user))

        assertEquals(user.toResponse(), service.me())

        verify(repository, times(1)).findByUsername("miru")
    }
}
