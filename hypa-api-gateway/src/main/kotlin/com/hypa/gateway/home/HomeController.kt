package com.hypa.gateway.home

import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/v1/home")
class HomeController(
    private val homeService: HomeService
) {

    @GetMapping
    fun getHome(
        @RequestParam(required = false)
        latitude: Double?,

        @RequestParam(required = false)
        longitude: Double?,

        @AuthenticationPrincipal
        jwt: Jwt
    ): HomeResponse {

        val userId = jwt.getClaim<Long>("userId")
            ?: throw ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "User ID missing from token"
            )

        return homeService.getHome(
            userId = userId,
            latitude = latitude,
            longitude = longitude
        )
    }
}