package com.hzokbe.miru.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(EntityNotFoundException::class)
    fun handleEntityNotFound(e: EntityNotFoundException) = ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.message)

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<Map<String, String>> {
        val errors = ex.bindingResult.fieldErrors.associate { it.field to (it.defaultMessage ?: "Invalid value") }

        return ResponseEntity.badRequest().body(errors)
    }

    @ExceptionHandler(UsernameAlreadyInUseException::class)
    fun handleUsernameAlreadyInUse() =
        ResponseEntity.status(HttpStatus.CONFLICT).body(mapOf("error" to "Username already in use."))

    @ExceptionHandler(EmailAlreadyInUseException::class)
    fun handleEmailAlreadyInUse() =
        ResponseEntity.status(HttpStatus.CONFLICT).body(mapOf("error" to "E-mail already in use."))

    @ExceptionHandler(UserNotFoundException::class)
    fun handleUserNotFound() =
        ResponseEntity.status(HttpStatus.UNAUTHORIZED).build<Void>()

    @ExceptionHandler(InvalidUsernameOrPasswordException::class)
    fun handleInvalidUsernameOrPassword() =
        ResponseEntity.status(HttpStatus.UNAUTHORIZED).build<Void>()

    @ExceptionHandler(AnimeNotFoundException::class)
    fun handleAnimeNotFound() =
        ResponseEntity.status(HttpStatus.NOT_FOUND).body(mapOf("error" to "Anime not found."))

    @ExceptionHandler(AnimeAlreadyInUserListException::class)
    fun handleAnimeAlreadyInUserList() =
        ResponseEntity.status(HttpStatus.CONFLICT).body(mapOf("error" to "Anime is already in the user's list."))

    @ExceptionHandler(MangaNotFoundException::class)
    fun handleMangaNotFound() =
        ResponseEntity.status(HttpStatus.NOT_FOUND).body(mapOf("error" to "Manga not found."))
}
