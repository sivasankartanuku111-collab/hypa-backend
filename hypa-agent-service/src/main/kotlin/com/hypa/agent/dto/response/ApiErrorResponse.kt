package com.hypa.agent.dto.response

import java.time.LocalDateTime

data class ApiErrorResponse(

    val success: Boolean = false,

    val message: String,

    val errors: Any? = null,

    val timestamp: LocalDateTime = LocalDateTime.now()
)