package com.hypa.backend.category.mapper

import com.hypa.backend.category.dto.CategoryResponse
import com.hypa.backend.category.entity.Category

fun Category.toResponse(): CategoryResponse {

    return CategoryResponse(

        id = id!!,

        name = name,

        description = description,

        imageUrl = imageUrl,

        iconUrl = iconUrl,

        themeColor = themeColor,

        displayOrder = displayOrder,

        isActive = isActive

    )

}