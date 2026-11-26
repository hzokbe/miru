package com.hzokbe.miru.filters

import com.hzokbe.miru.services.JwtService
import io.jsonwebtoken.JwtException
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtFilter(private val service: JwtService) : OncePerRequestFilter() {
    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        chain: FilterChain
    ) {
        val token = request.cookies?.firstOrNull { it.name == "jwt" }?.value

        if (token != null && SecurityContextHolder.getContext().authentication == null) {
            try {
                val claims = service.parse(token)

                val authorities = service.rolesOf(claims).map { SimpleGrantedAuthority("ROLE_$it") }

                SecurityContextHolder.getContext().authentication =
                    UsernamePasswordAuthenticationToken(claims.subject, null, authorities)
            } catch (e: JwtException) {
                SecurityContextHolder.clearContext()
            } catch (e: IllegalArgumentException) {
                SecurityContextHolder.clearContext()
            }
        }

        chain.doFilter(request, response)
    }
}
