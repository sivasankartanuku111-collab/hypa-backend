package com.hypa.gateway.home.dto

data class BookingResponse(
    val bookingId: String,
    val serviceName: String,
    val assistantName: String?,
    val assistantImage: String?,
    val amount: Double?,
    val status: String,
    val createdAt: String
)