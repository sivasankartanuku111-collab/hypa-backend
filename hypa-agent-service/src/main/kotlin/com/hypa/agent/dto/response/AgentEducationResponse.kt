package com.hypa.agent.dto.response


data class AgentEducationResponse(
    val id: Long,
    val applicationId: Long,
    val qualification: String,
    val institutionName: String,
    val fieldOfStudy: String?,
    val startYear: Int?,
    val endYear: Int?,
    val description: String?,
    val certificateUrl: String?
)