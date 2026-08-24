package com.hypa.agent.repository

import com.hypa.agent.entity.SubServiceEntity
import org.springframework.data.jpa.repository.JpaRepository

interface SubServiceRepository :
    JpaRepository<SubServiceEntity, Long> {

    fun findByServiceIdAndIsActiveTrueOrderByDisplayOrderAsc(
        serviceId: Long
    ): List<SubServiceEntity>
}