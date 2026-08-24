package com.hypa.agent.dto.response

import com.hypa.agent.entity.AgentApplicationStatus

data class AgentApplicationResponse(

    val applicationId: Long,

    val userId: Long,

    val status: AgentApplicationStatus,

    val fullName: String,

    val mobileNumber: String,

    val email: String?,

    val isPersonalInfoCompleted: Boolean
)