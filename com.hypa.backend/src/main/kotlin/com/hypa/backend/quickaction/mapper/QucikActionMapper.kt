package com.hypa.backend.quickaction.mapper


import com.hypa.backend.quickaction.dto.QuickActionResponse
import com.hypa.backend.quickaction.entity.QuickAction

fun QuickAction.toResponse(): QuickActionResponse {

    return QuickActionResponse(

        id = id!!,

        title = title,

        subtitle = subtitle,

        iconUrl = iconUrl,

        actionType = actionType,

        actionValue = actionValue,

        backgroundColor = backgroundColor,

        displayOrder = displayOrder,

        isActive = isActive

    )

}