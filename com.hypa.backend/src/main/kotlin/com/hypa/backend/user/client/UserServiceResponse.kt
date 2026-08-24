package com.hypa.backend.user.client


data class UserServiceResponse(
    val id: Long,
    val fullName: String,
    val mobileNumber: String,
    val email: String?,
    val role: String,
    val isVerified: Boolean,
    val isActive: Boolean
)