package com.hypa.agent.dto.request.order

import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import java.time.LocalDate
import java.time.LocalTime

data class CreateOrderRequest(

    @field:NotNull
    val serviceId: Long,

    @field:NotNull
    val addressId: Long,

    @field:Size(max = 2000)
    val description: String? = null,

    val scheduledDate: LocalDate? = null,

    val scheduledTime: LocalTime? = null,

    @field:DecimalMin(
        value = "0.0",
        message = "Estimated amount cannot be negative"
    )
    val estimatedAmount: Double? = null
)