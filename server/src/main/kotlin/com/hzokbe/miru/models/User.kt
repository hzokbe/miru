package com.hzokbe.miru.models

import com.hzokbe.miru.enums.UserRole
import com.hzokbe.miru.responses.UserResponse
import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import org.hibernate.validator.internal.constraintvalidators.bv.EmailValidator
import java.util.*

private val emailValidator = EmailValidator()

@Table(name = "users")
@Entity
class User private constructor(
    @Id
    var id: UUID = UUID.randomUUID(),
    @Column(columnDefinition = "VARCHAR(32)", nullable = false, unique = true)
    var username: String,
    @Column(columnDefinition = "VARCHAR(254)", nullable = false, unique = true)
    var email: String,
    @Column(columnDefinition = "VARCHAR(60)", nullable = false)
    var passwordHash: String,
    @Column(nullable = false, columnDefinition = "user_role")
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var role: UserRole = UserRole.USER,
    @ManyToMany
    @JoinTable(
        name = "animes_list",
        joinColumns = [JoinColumn(name = "user_id")],
        inverseJoinColumns = [JoinColumn(name = "anime_id")]
    )
    val animes: MutableSet<Anime> = mutableSetOf(),
    @ManyToMany
    @JoinTable(
        name = "mangas_list",
        joinColumns = [JoinColumn(name = "user_id")],
        inverseJoinColumns = [JoinColumn(name = "manga_id")]
    )
    val mangas: MutableSet<Manga> = mutableSetOf(),
    @ManyToMany
    @JoinTable(
        name = "favorite_animes_list",
        joinColumns = [JoinColumn(name = "user_id")],
        inverseJoinColumns = [JoinColumn(name = "anime_id")]
    )
    val favoriteAnimes: MutableSet<Anime> = mutableSetOf()
) {
    companion object {
        fun new(
            username: String,
            email: String,
            passwordHash: String,
            animes: MutableSet<Anime> = mutableSetOf(),
            mangas: MutableSet<Manga> = mutableSetOf(),
            favoriteAnimes: MutableSet<Anime> = mutableSetOf()
        ): User {
            require(username.isNotBlank()) { "Username cannot be blank." }

            require(email.isNotBlank()) { "E-mail cannot be blank." }

            require(emailValidator.isValid(email, null)) { "Email cannot be valid." }

            require(passwordHash.isNotBlank()) { "Password hash cannot be blank." }

            return User(
                username = username,
                email = email,
                passwordHash = passwordHash,
                animes = animes,
                mangas = mangas,
                favoriteAnimes = favoriteAnimes,
            )
        }
    }

    fun toResponse() = UserResponse(
        id = id,
        username = username,
        animes = animes.map { it.toResponse() },
        mangas = mangas.map { it.toResponse() },
        favoriteAnimes = favoriteAnimes.map { it.toResponse() },
    )
}
