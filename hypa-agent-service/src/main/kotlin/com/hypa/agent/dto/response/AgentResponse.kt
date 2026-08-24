package com.hypa.agent.dto.response

import com.hypa.agent.entity.OnboardingStatus
import java.time.LocalDate


data class AgentResponse(
    val id: Long,
    val userId: Long,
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
    val profileImage: String?,
    val experienceYears: Int?,
    val isVerified: Boolean,
    val isActive: Boolean,
    val isOnboardingCompleted: Boolean,
    val onboardingStatus: String
)