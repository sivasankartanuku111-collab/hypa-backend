package com.hypa.backend.banner.dto

data class CreateBannerRequest(

    val title: String,

    val subtitle: String,

    val imageUrl: String,

    val actionType: String,

    val actionValue: String,

    val displayOrder: Int

)