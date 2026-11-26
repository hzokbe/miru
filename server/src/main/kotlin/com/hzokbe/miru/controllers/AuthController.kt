package com.hzokbe.miru.controllers

import com.hzokbe.miru.requests.SignInRequest
import com.hzokbe.miru.requests.SignUpRequest
import com.hzokbe.miru.services.AuthService
import jakarta.validation.Valid
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseCookie
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.Duration

@RestController
@RequestMapping("/auth")
class AuthController(val service: AuthService) {
    @PostMapping("/sign-up")
    fun signUp(@Valid @RequestBody request: SignUpRequest) = service.signUp(request)

    @PostMapping("/sign-in")
    fun signIn(@Valid @RequestBody request: SignInRequest): ResponseEntity<Void> {
        val cookie = ResponseCookie
            .from("jwt", service.signIn(request))
            .httpOnly(true)
            .maxAge(Duration.ofHours(1))
            .path("/")
            .sameSite("strict")
            .secure(false)
            .build()

        return ResponseEntity
            .status(HttpStatus.OK)
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .build()
    }

    @GetMapping("/me")
    fun me() = service
        .me()
        ?.let { ResponseEntity.status(HttpStatus.OK).body(it) }
        ?: ResponseEntity.status(HttpStatus.FORBIDDEN).build()

    @PostMapping("/sign-out")
    fun signOut(): ResponseEntity<Void> {
        val cookie = ResponseCookie
            .from("jwt", "")
            .httpOnly(true)
            .maxAge(Duration.ZERO)
            .path("/")
            .sameSite("strict")
            .secure(false)
            .build()

        return ResponseEntity
            .status(HttpStatus.OK)
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .build()
    }
}
