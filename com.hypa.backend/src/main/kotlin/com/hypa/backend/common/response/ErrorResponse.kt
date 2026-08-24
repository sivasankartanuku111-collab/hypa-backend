package com.hypa.backend.common.response


import java.time.LocalDateTime

data class ErrorResponse(
    val success: Boolean = false,
    val message: String,
    val errors: List<String>? = null,
    val timestamp: LocalDateTime = LocalDateTime.now()
)