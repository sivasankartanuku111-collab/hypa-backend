package com.hypa.backend.service.dto

import java.math.BigDecimal

data class UpdateServiceRequest(

    val categoryId: Long,

    val name: String,

    val shortDescription: String?,

    val description: String?,

    val thumbnailUrl: String,

    val startingPrice: BigDecimal,

    val durationMinutes: Int,

    val featured: Boolean,

    val popular: Boolean,

    val active: Boolean,

    val displayOrder: Int

)