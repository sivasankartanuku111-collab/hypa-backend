package com.hypa.agent.dto.request.address


import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class UpdateAddressRequest(

    @field:NotBlank
    val addressType: String,

    @field:NotBlank
    val fullName: String,

    @field:NotBlank
    @field:Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Invalid mobile number"
    )
    val mobileNumber: String,

    @field:NotBlank
    @field:Size(max = 500)
    val addressLine1: String,

    @field:Size(max = 500)
    val addressLine2: String? = null,

    @field:NotBlank
    val city: String,

    @field:NotBlank
    val state: String,

    @field:NotBlank
    @field:Pattern(
        regexp = "^[0-9]{6}$",
        message = "Invalid pincode"
    )
    val pincode: String,

    val latitude: Double? = null,

    val longitude: Double? = null,

    val isDefault: Boolean = false
)