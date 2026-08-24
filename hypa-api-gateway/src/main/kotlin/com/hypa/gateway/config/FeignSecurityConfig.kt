package com.hypa.gateway.config

import feign.RequestInterceptor
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken

@Configuration
class FeignSecurityConfig {

    @Bean
    fun bearerTokenRequestInterceptor(): RequestInterceptor {

        return RequestInterceptor { requestTemplate ->

            val authentication =
                SecurityContextHolder
                    .getContext()
                    .authentication

            if (authentication is JwtAuthenticationToken) {

                val token =
                    authentication.token.tokenValue

                requestTemplate.header(
                    "Authorization",
                    "Bearer $token"
                )
            }
        }
    }
}