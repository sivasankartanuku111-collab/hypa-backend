package com.hypa.gateway.home.dto

data class NavigationResponse(

    val route: String,

    val navigationType: String = "SCREEN",

    val parameters: Map<String, String> = emptyMap()
)