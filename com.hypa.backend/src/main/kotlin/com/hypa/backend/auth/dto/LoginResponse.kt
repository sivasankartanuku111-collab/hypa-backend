package com.hypa.backend.auth.dto

data class LoginResponse(

    val accessToken: String,

    val tokenType: String = "Bearer",

    val userId: Long,

    val mobileNumber: String,

    val role: String
)