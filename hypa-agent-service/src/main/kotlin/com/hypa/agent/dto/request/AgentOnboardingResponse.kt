package com.hypa.agent.dto.request

import com.hypa.agent.entity.OnboardingStatus

data class AgentOnboardingResponse(

    val userId: Long,

    val agentId: Long,

    val status: OnboardingStatus,

    val completed: Boolean,

    val personalInfoCompleted: Boolean,

    val servicesCompleted: Boolean,

    val educationCompleted: Boolean,

    val skillsCompleted: Boolean,

    val kycCompleted: Boolean,

    val missingSections: List<String>
)