package com.hypa.backend.user.dto

data class UserResponse(
    val id: Long,
    val fullName: String,
    val mobileNumber: String,
    val email: String?,
    val role: String,
    val isVerified: Boolean,
    val isActive: Boolean
)