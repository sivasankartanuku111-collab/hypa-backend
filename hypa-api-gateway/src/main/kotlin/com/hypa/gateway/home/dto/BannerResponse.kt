package com.hypa.gateway.home.dto

data class BannerResponse(
    val id: Long,
    val title: String,
    val description: String?,
    val imageUrl: String?,
    val actionType: String?,
    val actionId: String?,
    val displayOrder: Int
)