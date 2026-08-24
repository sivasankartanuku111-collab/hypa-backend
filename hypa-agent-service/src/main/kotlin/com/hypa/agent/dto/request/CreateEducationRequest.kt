package com.hypa.agent.dto.request

import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class CreateEducationRequest(

    @field:NotBlank(
        message = "Qualification is required"
    )
    val qualification: String,

    @field:NotBlank(
        message = "Institution name is required"
    )
    val institutionName: String,

    val fieldOfStudy: String? = null,

    @field:Min(1950)
    @field:Max(2100)
    val startYear: Int? = null,

    @field:Min(1950)
    @field:Max(2100)
    val endYear: Int? = null,

    val description: String? = null,

    val certificateUrl: String? = null
)