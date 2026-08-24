package com.hypa.gateway.home.dto


data class AgentResponse(
    val id: String,
    val name: String,
    val profileImage: String?,
    val rating: Double,
    val distance: Double?,
    val hourlyRate: Double?,
    val skills: List<String>,
    val isOnline: Boolean
)