package com.hypa.backend.auth.jwt


import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Service
import java.nio.charset.StandardCharsets
import java.util.Date

@Service
class JwtService(
    private val jwtProperties: JwtProperties
) {

    private val key = Keys.hmacShaKeyFor(
        jwtProperties.secret.toByteArray(StandardCharsets.UTF_8)
    )

    fun generateAccessToken(
        userId: Long,
        mobile: String,
        role: String
    ): String {

        return Jwts.builder()
            .subject(mobile)
            .claim("userId", userId)
            .claim("role", role)
            .issuedAt(Date())
            .expiration(
                Date(
                    System.currentTimeMillis() +
                            jwtProperties.expiration
                )
            )
            .signWith(key, Jwts.SIG.HS256)
            .compact()
    }

    fun extractAllClaims(token: String): Claims {
        return Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .payload
    }

    fun extractMobile(token: String): String {
        return extractAllClaims(token).subject
    }

    fun isTokenValid(token: String): Boolean {
        return try {
            extractAllClaims(token)
            true
        } catch (ex: Exception) {
            false
        }
    }
}