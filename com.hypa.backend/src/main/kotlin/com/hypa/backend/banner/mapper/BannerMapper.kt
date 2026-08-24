package com.hypa.backend.banner.mapper

import com.hypa.backend.banner.dto.BannerResponse
import com.hypa.backend.banner.entity.Banner

fun Banner.toResponse() = BannerResponse(

    id = id!!,
    title = title,
    subtitle = subtitle,
    imageUrl = imageUrl,
    actionType = actionType,
    actionValue = actionValue,
    displayOrder = displayOrder,
    active = active

)