package com.hypa.backend.auth.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

data class VerifyOtpRequest(

    @field:NotBlank
    @field:Pattern(regexp = "^[6-9]\\d{9}$")
    val mobileNumber: String,

    @field:NotBlank
    @field:Pattern(regexp = "^\\d{6}$")
    val otp: String
)