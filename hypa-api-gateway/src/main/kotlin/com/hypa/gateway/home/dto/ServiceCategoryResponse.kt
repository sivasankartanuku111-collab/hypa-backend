package com.hypa.gateway.home.dto

data class ServiceCategoryResponse(
    val id: Long,
    val name: String,
    val description: String?,
    val iconUrl: String?,
    val displayOrder: Int
)