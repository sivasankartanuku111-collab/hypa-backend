package com.hypa.backend.auth.dto

data class VerifyOtpResponse(
    val success: Boolean,
    val message: String,
    val isNewUser: Boolean,
    val accessToken: String,
    val refreshToken: String?,
    val tokenType: String = "Bearer",
    val expiresIn: Long,
    val user: UserResponse
)