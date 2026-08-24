package com.hypa.agent.repository

import com.hypa.agent.entity.AgentApplicationLocationEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface AgentApplicationLocationRepository :
    JpaRepository<AgentApplicationLocationEntity, Long> {

    fun findByApplicationId(
        applicationId: Long
    ): Optional<AgentApplicationLocationEntity>

    fun existsByApplicationId(
        applicationId: Long
    ): Boolean
}