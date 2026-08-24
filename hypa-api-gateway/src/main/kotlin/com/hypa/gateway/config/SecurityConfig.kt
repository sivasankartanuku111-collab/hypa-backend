package com.hypa.gateway.config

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

            // =====================================================
            // CSRF
            // =====================================================

            .csrf {
                it.disable()
            }


            // =====================================================
            // STATELESS
            // JWT based authentication
            // =====================================================

            .sessionManagement {
                it.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            }


            // =====================================================
            // AUTHORIZATION
            // =====================================================

            .authorizeHttpRequests {

                it


                    // =================================================
                    // SWAGGER / OPENAPI
                    // =================================================

                    .requestMatchers(
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/v3/api-docs",
                        "/v3/api-docs/**"
                    )
                    .permitAll()


                    // =================================================
                    // ACTUATOR
                    // =================================================

                    .requestMatchers(
                        "/actuator/**"
                    )
                    .permitAll()


                    // =================================================
                    // AUTH SERVICE
                    //
                    // Login happens before JWT exists.
                    // =================================================

                    .requestMatchers(
                        "/api/v1/auth/send-otp",
                        "/api/v1/auth/verify-otp",
                        "/api/v1/auth/refresh-token"
                    )
                    .permitAll()


                    // =================================================
                    // PUBLIC SERVICE CATALOG
                    //
                    // Used by Home / Service screens.
                    // =================================================

                    .requestMatchers(
                        "/api/v1/service-categories",
                        "/api/v1/service-categories/**",

                        "/api/v1/services",
                        "/api/v1/services/**",

                        "/api/v1/sub-services",
                        "/api/v1/sub-services/**"
                    )
                    .permitAll()


                    // =================================================
                    // AGENT TEST API
                    //
                    // Only this test endpoint is public.
                    // =================================================

                    .requestMatchers(
                        "/api/v1/agents/test"
                    )
                    .permitAll()


                    // =================================================
                    // USER SERVICE
                    //
                    // JWT REQUIRED
                    // =================================================

                    .requestMatchers(
                        "/api/v1/users/**"
                    )
                    .authenticated()


                    // =================================================
                    // AGENT SERVICE
                    //
                    // Profile
                    // Services
                    // Education
                    // Skills
                    // KYC
                    // Onboarding
                    // Selfie
                    // etc.
                    //
                    // JWT REQUIRED
                    // =================================================

                    .requestMatchers(
                        "/api/v1/agents/**"
                    )
                    .authenticated()


                    // =================================================
                    // ADDRESS
                    //
                    // JWT REQUIRED
                    // =================================================

                    .requestMatchers(
                        "/api/v1/addresses/**"
                    )
                    .authenticated()


                    // =================================================
                    // ORDER
                    //
                    // JWT REQUIRED
                    // =================================================

                    .requestMatchers(
                        "/api/v1/orders/**"
                    )
                    .authenticated()


                    // =================================================
                    // BOOKING
                    //
                    // We will use this when Booking APIs are created.
                    // =================================================

                    .requestMatchers(
                        "/api/v1/bookings/**"
                    )
                    .authenticated()


                    // =================================================
                    // PAYMENT
                    //
                    // We will use this when Payment APIs are created.
                    // =================================================

                    .requestMatchers(
                        "/api/v1/payments/**"
                    )
                    .authenticated()


                    // =================================================
                    // EVERYTHING ELSE
                    //
                    // Secure by default.
                    // =================================================

                    .anyRequest()
                    .authenticated()
            }


            // =====================================================
            // JWT RESOURCE SERVER
            // =====================================================

            .oauth2ResourceServer {
                it.jwt {}
            }


        return http.build()
    }
}