package com.hypa.backend.config

import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain


@Configuration
class SecurityConfig {

    private val logger =
        LoggerFactory.getLogger(SecurityConfig::class.java)

    @Bean
    fun securityFilterChain(
        http: HttpSecurity
    ): SecurityFilterChain {

        logger.info("======================================")
        logger.info("Creating Auth Service SecurityFilterChain")
        logger.info("======================================")

        http
            .csrf {
                logger.info("CSRF disabled")
                it.disable()
            }

            .sessionManagement {
                logger.info("Session policy: STATELESS")

                it.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            }

            .authorizeHttpRequests {

                logger.info("Configuring authorization rules")

                it
                    .requestMatchers(
                        "/api/v1/auth/send-otp",
                        "/api/v1/auth/verify-otp",
                        "/api/v1/auth/refresh-token",
                        "/actuator/**"
                    )
                    .permitAll()

                    .anyRequest()
                    .authenticated()
            }

        logger.info("SecurityFilterChain configuration completed")

        return http.build()
    }
}