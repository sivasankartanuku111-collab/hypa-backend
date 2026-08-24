package com.hypa.backend.service.dto

import java.math.BigDecimal

data class ServiceResponse(

    val id: Long,

    val categoryId: Long,

    val categoryName: String,

    val name: String,

    val shortDescription: String?,

    val description: String?,

    val thumbnailUrl: String,

    val startingPrice: BigDecimal,

    val durationMinutes: Int,

    val rating: Double,

    val totalReviews: Int,

    val featured: Boolean,

    val popular: Boolean,

    val active: Boolean,

    val displayOrder: Int

)