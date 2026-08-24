package com.hypa.backend.auth.dto

data class SendOtpResponse(
    val mobileNumber: String,
    val otp: String,
    val expiresInSeconds: Long
)