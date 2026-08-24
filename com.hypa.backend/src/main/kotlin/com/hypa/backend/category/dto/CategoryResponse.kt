package com.hypa.backend.category.dto

data class CategoryResponse(

    val id: Long,

    val name: String,

    val description: String?,

    val imageUrl: String,

    val iconUrl: String?,

    val themeColor: String,

    val displayOrder: Int,

    val isActive: Boolean

)