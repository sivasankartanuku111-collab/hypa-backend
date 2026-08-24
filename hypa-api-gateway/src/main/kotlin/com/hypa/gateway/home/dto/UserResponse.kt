package com.hypa.gateway.home.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class UserResponse(

    val id: Long,

    val fullName: String,

    val mobileNumber: String,

    val email: String?,

    val gender: String?,

    val profileImageUrl: String?,

    val role: String,

    val activeMode: String,

    @JsonProperty("verified")
    val isVerified: Boolean,

    @JsonProperty("active")
    val isActive: Boolean
)