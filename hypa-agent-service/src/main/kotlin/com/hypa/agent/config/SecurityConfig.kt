package com.hypa.agent.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain

@Configuration
class SecurityConfig {

    @Bean
    fun securityFilterChain(
        http: HttpSecurity
    ): SecurityFilterChain {

        http
            .csrf {
                it.disable()
            }

            .sessionManagement {
                it.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            }

            .authorizeHttpRequests {

                it

                    // ==========================================
                    // SWAGGER / OPENAPI
                    // ==========================================

                    .requestMatchers(
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/v3/api-docs",
                        "/v3/api-docs/**"
                    )
                    .permitAll()


                    // ==========================================
                    // AUTH
                    // ==========================================

                    .requestMatchers(
                        "/api/v1/auth/send-otp",
                        "/api/v1/auth/verify-otp",
                        "/api/v1/auth/refresh-token",
                        "/actuator/**"
                    )
                    .permitAll()


                    // ==========================================
                    // PUBLIC APIs
                    // ==========================================

                    .requestMatchers(
                        "/api/v1/service-categories",
                        "/api/v1/service-categories/**",
                        "/api/v1/services",
                        "/api/v1/services/**",
                        "/api/v1/sub-services",
                        "/api/v1/sub-services/**",
                        "/api/v1/agents/test"
                    )
                    .permitAll()


                    // ==========================================
                    // EVERYTHING ELSE REQUIRES JWT
                    // ==========================================

                    .anyRequest()
                    .authenticated()
            }

            .oauth2ResourceServer {
                it.jwt { }
            }

        return http.build()
    }
}