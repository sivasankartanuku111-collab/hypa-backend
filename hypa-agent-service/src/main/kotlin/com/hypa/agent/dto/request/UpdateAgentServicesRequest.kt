package com.hypa.agent.dto.request

import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty

data class UpdateAgentServicesRequest(

    @field:NotEmpty(
        message = "At least one service must be selected"
    )
    @field:Valid
    val selections: List<AgentServiceSelectionRequest>
)