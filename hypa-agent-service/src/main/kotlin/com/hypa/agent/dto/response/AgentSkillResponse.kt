package com.hypa.agent.dto.response

data class AgentSkillResponse(
    val id: Long,
    val applicationId: Long,
    val skillName: String,
    val skillLevel: String,
    val experienceYears: Int?,
    val description: String?
)