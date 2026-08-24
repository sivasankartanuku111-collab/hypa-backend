package com.hypa.gateway.home.dto

data class TopBarResponse(

    val greeting: String,

    val userName: String,

    val location: String,

    val profileImage: String,

    val notificationCount: Int,

    val notification: NavigationResponse
)