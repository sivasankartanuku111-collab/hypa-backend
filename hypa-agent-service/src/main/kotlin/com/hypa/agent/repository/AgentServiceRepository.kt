package com.hypa.agent.repository

import com.hypa.agent.entity.AgentServiceEntity
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository


interface AgentServiceRepository :
    JpaRepository<AgentServiceEntity, Long> {

    @EntityGraph(
        attributePaths = [
            "service",
            "subService"
        ]
    )
    fun findByAgentId(
        agentId: Long
    ): List<AgentServiceEntity>

    fun existsByAgentIdAndServiceIdAndSubServiceId(
        agentId: Long,
        serviceId: Long,
        subServiceId: Long
    ): Boolean

    fun deleteByAgentId(
        agentId: Long
    )
}