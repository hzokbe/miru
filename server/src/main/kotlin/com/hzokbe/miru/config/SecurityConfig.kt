package com.hzokbe.miru.config

import com.hzokbe.miru.filters.JwtFilter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

@Configuration
@EnableWebSecurity
class SecurityConfig(private val jwtFilter: JwtFilter) {
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain =
        http
            .csrf { it.disable() }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .authorizeHttpRequests {
                it.requestMatchers(HttpMethod.GET, "/animes/**").permitAll()

                it.requestMatchers(HttpMethod.GET, "/mangas/**").permitAll()

                it.requestMatchers(HttpMethod.POST, "/auth/sign-up").permitAll()

                it.requestMatchers(HttpMethod.POST, "/auth/sign-in").permitAll()

                it.requestMatchers(HttpMethod.GET, "/auth/me").authenticated()

                it.requestMatchers(HttpMethod.POST, "/auth/sign-out").authenticated()

                it.requestMatchers(HttpMethod.POST, "/users/{userId}/animes/list").authenticated()

                it.requestMatchers(HttpMethod.POST, "/users/{userId}/mangas/list").authenticated()

                it.requestMatchers(HttpMethod.POST, "/users/{userId}/animes/favorites").authenticated()
            }
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter::class.java)
            .build()

    @Bean
    fun passwordEncoder() = BCryptPasswordEncoder()
}
