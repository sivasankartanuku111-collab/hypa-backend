package com.hypa.backend.user.client


import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody



@FeignClient(name = "user-service")
interface UserServiceClient {

    @PostMapping("/api/v1/internal/users/ensure")
    fun ensureUser(
        @RequestBody request: EnsureUserRequest
    ): EnsureUserResponse
}