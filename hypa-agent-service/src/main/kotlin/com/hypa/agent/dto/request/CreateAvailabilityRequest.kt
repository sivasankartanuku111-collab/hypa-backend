package com.hypa.agent.dto.request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty

import jakarta.validation.constraints.NotNull
import java.time.LocalTime

data class CreateAvailabilityRequest(

    @field:NotNull(
        message = "Availability status is required"
    )
    val isAvailable: Boolean,

    @field:NotEmpty(
        message = "At least one available day is required"
    )
    val days: List<String>,

    val startTime: LocalTime? = null,

    val endTime: LocalTime? = null
)