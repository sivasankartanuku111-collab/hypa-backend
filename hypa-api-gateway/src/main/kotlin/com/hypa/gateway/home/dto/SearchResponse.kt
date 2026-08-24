package com.hypa.gateway.home.dto

data class SearchResponse(

    val placeholder: String,

    val aiTitle: String,

    val aiSubtitle: String,

    val quickBookTitle: String,

    val quickBookSubtitle: String,

    val navigation: NavigationResponse,

    val aiNavigation: NavigationResponse
)