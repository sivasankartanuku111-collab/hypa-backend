package com.hypa.agent.dto.response

data class SubServiceResponse(

    val id: Long,

    val serviceId: Long,

    val name: String,

    val description: String?,

    val iconUrl: String?,

    val displayOrder: Int
)