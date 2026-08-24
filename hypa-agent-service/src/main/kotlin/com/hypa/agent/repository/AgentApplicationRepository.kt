package com.hypa.agent.repository

import com.hypa.agent.entity.AgentApplicationEntity
import com.hypa.agent.entity.AgentApplicationStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AgentApplicationRepository :
    JpaRepository<AgentApplicationEntity, Long> {

    fun findByIdAndUserId(
        id: Long,
        userId: Long
    ): AgentApplicationEntity?

    fun findByUserIdAndStatus(
        userId: Long,
        status: AgentApplicationStatus
    ): AgentApplicationEntity?

    fun existsByUserIdAndStatus(
        userId: Long,
        status: AgentApplicationStatus
    ): Boolean
}