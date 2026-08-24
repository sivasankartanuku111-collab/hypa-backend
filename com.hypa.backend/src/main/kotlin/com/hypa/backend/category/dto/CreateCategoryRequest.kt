package com.hypa.backend.category.dto

data class CreateCategoryRequest(

    val name: String,

    val description: String?,

    val imageUrl: String,

    val iconUrl: String?,

    val themeColor: String,

    val displayOrder: Int

)