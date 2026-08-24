package com.hypa.backend.user.client


data class EnsureUserResponse(
    val user: UserServiceUserResponse,
    val newUser: Boolean
)