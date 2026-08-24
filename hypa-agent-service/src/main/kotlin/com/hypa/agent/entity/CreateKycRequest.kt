package com.hypa.agent.entity

import jakarta.validation.constraints.NotBlank

data class CreateKycRequest(

    @field:NotBlank(
        message = "Document type is required"
    )
    val documentType: String,

    @field:NotBlank(
        message = "Document number is required"
    )
    val documentNumber: String
)