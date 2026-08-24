package com.hypa.agent.dto.response

data class AgentServiceResponse(

    val id: Long,

    val agentId: Long,

    val serviceId: Long,

    val serviceName: String,

    val subServiceId: Long,

    val subServiceName: String
)