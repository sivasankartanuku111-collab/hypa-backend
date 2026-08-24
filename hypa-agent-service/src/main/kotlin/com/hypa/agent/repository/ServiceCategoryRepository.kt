package com.hypa.agent.repository

import com.hypa.agent.entity.ServiceCategoryEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ServiceCategoryRepository :
    JpaRepository<ServiceCategoryEntity, Long> {

    fun findByIsActiveTrueOrderByDisplayOrderAsc():
            List<ServiceCategoryEntity>
}