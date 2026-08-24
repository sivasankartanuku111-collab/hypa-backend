package com.hypa.backend.auth.jwt

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtService: JwtService
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {

        val authHeader = request.getHeader("Authorization")

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response)
            return
        }

        val token = authHeader.substring(7)

        println("Authorization Header: $authHeader")
        println("Token Valid: ${jwtService.isTokenValid(token)}")

        try {

            if (jwtService.isTokenValid(token)) {

                val mobile = jwtService.extractMobile(token)

                val authentication = UsernamePasswordAuthenticationToken(
                    mobile,
                    null,
                    emptyList()
                )

                println("Authentication set for mobile: $mobile")
                SecurityContextHolder.getContext().authentication = authentication
            }

        } catch (ex: Exception) {
            SecurityContextHolder.clearContext()
        }

        filterChain.doFilter(request, response)
    }
}