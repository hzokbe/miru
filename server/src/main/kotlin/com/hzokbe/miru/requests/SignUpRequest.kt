package com.hzokbe.miru.requests

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class SignUpRequest(
    @field:NotBlank(message = "Username cannot be blank.")
    val username: String,
    @field:NotBlank(message = "E-mail cannot be blank.")
    @field:Email(message = "E-mail must be a valid address.")
    val email: String,
    @field:NotBlank(message = "Password cannot be blank.")
    @field:Size(min = 8, message = "Password must be at least 8 characters long.")
    val password: String,
)
