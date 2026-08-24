package com.hypa.backend.banner.dto

data class BannerResponse(

    val id: Long,

    val title: String,

    val subtitle: String,

    val imageUrl: String,

    val actionType: String,

    val actionValue: String,

    val displayOrder: Int,

    val active: Boolean

)