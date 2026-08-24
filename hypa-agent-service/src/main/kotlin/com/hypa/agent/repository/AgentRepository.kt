package com.hypa.agent.repository


import com.hypa.agent.entity.AgentEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional


interface AgentRepository : JpaRepository<AgentEntity, Long> {

    fun findByUserId(
        userId: Long
    ): Optional<AgentEntity>

    fun existsByUserId(
        userId: Long
    ): Boolean

    fun findByMobileNumber(
        mobileNumber: String
    ): Optional<AgentEntity>
}