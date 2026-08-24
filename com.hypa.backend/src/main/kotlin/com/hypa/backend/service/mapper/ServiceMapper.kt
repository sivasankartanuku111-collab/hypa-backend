package com.hypa.backend.service.mapper

import com.hypa.backend.service.dto.ServiceResponse
import com.hypa.backend.service.entity.Service

fun Service.toResponse(): ServiceResponse {

    return ServiceResponse(

        id = id!!,

        categoryId = category.id!!,

        categoryName = category.name,

        name = name,

        shortDescription = shortDescription,

        description = description,

        thumbnailUrl = thumbnailUrl,

        startingPrice = startingPrice,

        durationMinutes = durationMinutes,

        rating = rating,

        totalReviews = totalReviews,

        featured = featured,

        popular = popular,

        active = active,

        displayOrder = displayOrder

    )

}