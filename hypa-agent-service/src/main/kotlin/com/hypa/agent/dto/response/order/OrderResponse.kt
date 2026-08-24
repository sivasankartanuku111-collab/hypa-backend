package com.hypa.agent.dto.response.order

import com.hypa.agent.entity.order.OrderStatus
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

data class OrderResponse(

    val id: Long,

    val userId: Long,

    val serviceId: Long,

    val addressId: Long,

    val description: String?,

    val scheduledDate: LocalDate?,

    val scheduledTime: LocalTime?,

    val estimatedAmount: Double?,

    val status: OrderStatus,

    val createdAt: LocalDateTime,

    val updatedAt: LocalDateTime
)