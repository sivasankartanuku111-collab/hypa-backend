package com.hypa.backend.user.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
data class UpdateUserRequest(
    val fullname: String,
    val email: String?,
    val gender: String
)