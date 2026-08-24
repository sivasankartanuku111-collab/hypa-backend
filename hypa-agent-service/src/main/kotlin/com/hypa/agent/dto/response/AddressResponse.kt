package com.hypa.agent.dto.response

import java.time.LocalDateTime

data class AddressResponse(

    val id: Long,

    val userId: Long,

    val addressType: String,

    val fullName: String,

    val mobileNumber: String,

    val addressLine1: String,

    val addressLine2: String?,

    val city: String,

    val state: String,

    val pincode: String,

    val latitude: Double?,

    val longitude: Double?,

    val isDefault: Boolean,

    val createdAt: LocalDateTime,

    val updatedAt: LocalDateTime
)