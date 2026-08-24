package com.hypa.backend.auth.dto


import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

data class SendOtpRequest(

    @field:NotBlank(message = "Mobile number is required")
    @field:Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Invalid mobile number"
    )
    val mobileNumber: String
)