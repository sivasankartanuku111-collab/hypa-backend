package com.hypa.backend.user.client

data class UserServiceUserResponse(
    val id: Long,
    val fullName: String,
    val mobileNumber: String,
    val email: String?,
    val role: String,
    val active: Boolean,
    val verified: Boolean
)