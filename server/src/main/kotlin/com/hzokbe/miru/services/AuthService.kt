package com.hzokbe.miru.services

import com.hzokbe.miru.exceptions.EmailAlreadyInUseException
import com.hzokbe.miru.exceptions.InvalidUsernameOrPasswordException
import com.hzokbe.miru.exceptions.UserNotFoundException
import com.hzokbe.miru.exceptions.UsernameAlreadyInUseException
import com.hzokbe.miru.models.User
import com.hzokbe.miru.repositories.UserRepository
import com.hzokbe.miru.requests.SignInRequest
import com.hzokbe.miru.requests.SignUpRequest
import com.hzokbe.miru.responses.UserResponse
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val repository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService
) {
    fun signUp(request: SignUpRequest): UserResponse {
        val rawPassword = request.password

        require(rawPassword.isNotBlank()) { "Password cannot be blank." }

        require(rawPassword.length >= 8) { "Password must be at least 8 characters." }

        if (repository.existsByUsername(request.username)) {
            throw UsernameAlreadyInUseException()
        }

        if (repository.existsByEmail(request.email)) {
            throw EmailAlreadyInUseException()
        }

        val passwordHash = passwordEncoder.encode(rawPassword)!!

        return repository.save(User.new(request.username, request.email, passwordHash)).toResponse()
    }

    fun signIn(request: SignInRequest): String {
        val optionalUser = repository.findByUsername(request.username)

        if (optionalUser.isEmpty) {
            throw UserNotFoundException()
        }

        val user = optionalUser.get()

        if (!passwordEncoder.matches(request.password, user.passwordHash)) {
            throw InvalidUsernameOrPasswordException()
        }

        return jwtService.generate(user.username, listOf(user.role).map { it.name })
    }

    fun me() = SecurityContextHolder.getContext().authentication?.principal?.let {
        repository.findByUsername(it as String).map(User::toResponse).orElse(null)
    }
}
