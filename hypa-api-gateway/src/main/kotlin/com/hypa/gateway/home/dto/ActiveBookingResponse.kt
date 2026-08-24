package com.hypa.gateway.home.dto

data class ActiveBookingResponse(
    val bookingId: String,
    val assistant: AgentResponse?,
    val serviceName: String,
    val status: String,
    val startTime: String?,
    val estimatedEndTime: String?,
    val amount: Double?
)