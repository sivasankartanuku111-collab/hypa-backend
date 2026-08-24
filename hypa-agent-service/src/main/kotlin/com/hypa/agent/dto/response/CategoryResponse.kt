package com.hypa.agent.dto.response

data class CategoryResponse(
    val id: Long,
    val name: String,
    val icon: String?,
    val image: String?,
    val description: String?,
    val isActive: Boolean
)