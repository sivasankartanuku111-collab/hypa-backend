package com.hypa.agent.repository


import com.hypa.agent.entity.AgentAvailabilityEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface AgentAvailabilityRepository :
    JpaRepository<AgentAvailabilityEntity, Long> {

    fun findByApplicationId(
        applicationId: Long
    ): Optional<AgentAvailabilityEntity>

    fun existsByApplicationId(
        applicationId: Long
    ): Boolean
}