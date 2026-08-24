package com.hypa.agent.dto.request

import jakarta.validation.constraints.NotEmpty


data class AgentServiceSelectionRequest(
    val serviceId: Long,
    val subServiceIds: List<Long>
)