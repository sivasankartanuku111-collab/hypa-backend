package com.hypa.agent.dto.request


import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import java.time.LocalDate

data class CreateAgentRequest(
    val fullName: String,
    val mobileNumber: String,
    val email: String?,
    val gender: String?,
    val dateOfBirth: LocalDate?,
    val address: String?,
    val city: String?,
    val state: String?,
    val pincode: String?,
    val bio: String?,
    val experienceYears: Int?
)