package com.hypa.agent.dto.request

import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class CreateSkillRequest(

    @field:NotBlank(
        message = "Skill name is required"
    )
    val skillName: String,

    @field:NotBlank(
        message = "Skill level is required"
    )
    val skillLevel: String,

    @field:Min(0)
    @field:Max(100)
    val experienceYears: Int? = null,

    val description: String? = null
)