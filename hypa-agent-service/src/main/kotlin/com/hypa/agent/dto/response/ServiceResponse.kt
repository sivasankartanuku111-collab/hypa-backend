package com.hypa.agent.dto.response

data class ServiceResponse(

    val id: Long,

    val categoryId: Long,

    val name: String,

    val description: String?,

    val iconUrl: String?,

    val displayOrder: Int
)