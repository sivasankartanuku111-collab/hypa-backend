package com.hypa.backend.quickaction.dto

data class UpdateQuickActionRequest(

    val title: String,

    val subtitle: String?,

    val iconUrl: String,

    val actionType: String,

    val actionValue: String,

    val backgroundColor: String,

    val displayOrder: Int,

    val isActive: Boolean

)