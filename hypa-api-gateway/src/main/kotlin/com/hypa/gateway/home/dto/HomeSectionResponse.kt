package com.hypa.gateway.home.dto

data class HomeSectionResponse(

    val id: String,

    val type: String,

    val title: String,

    val subtitle: String?,

    val displayOrder: Int,

    val showViewAll: Boolean,

    val viewAllNavigation: NavigationResponse?,

    val items: List<HomeItemResponse>
)