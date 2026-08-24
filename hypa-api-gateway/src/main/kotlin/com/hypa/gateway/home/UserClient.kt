package com.hypa.gateway.home

import com.hypa.gateway.config.FeignSecurityConfig
import com.hypa.gateway.home.dto.UserResponse
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

@FeignClient(
    name = "USER-SERVICE",
    configuration = [FeignSecurityConfig::class]
)
interface UserClient {

    @GetMapping("/api/v1/users/{id}")
    fun getUser(
        @PathVariable("id") id: Long
    ): UserResponse
}