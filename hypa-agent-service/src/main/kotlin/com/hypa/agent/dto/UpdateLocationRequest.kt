package com.hypa.agent.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class UpdateLocationRequest(

    @field:NotNull(
        message = "Latitude is required"
    )
    val latitude: Double,

    @field:NotNull(
        message = "Longitude is required"
    )
    val longitude: Double,

    val address: String? = null,

    val city: String? = null,

    val state: String? = null,

    val pincode: String? = null
)