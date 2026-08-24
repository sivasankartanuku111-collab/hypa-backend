package com.hypa.agent.repository

import com.hypa.agent.entity.ServiceEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ServiceRepository :
    JpaRepository<ServiceEntity, Long> {

    fun findByCategoryIdAndIsActiveTrueOrderByDisplayOrderAsc(
        categoryId: Long
    ): List<ServiceEntity>
}