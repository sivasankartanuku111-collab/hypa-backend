package com.hypa.agent.repository

import com.hypa.agent.entity.AgentKycEntity
import com.hypa.agent.entity.KycVerificationStatus
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface AgentKycRepository :
    JpaRepository<AgentKycEntity, Long> {

    fun findByApplicationId(
        applicationId: Long
    ): Optional<AgentKycEntity>

    fun existsByApplicationId(
        applicationId: Long
    ): Boolean

    fun findByVerificationStatus(
        status: KycVerificationStatus
    ): List<AgentKycEntity>

    fun findAllByApplicationId(
        applicationId: Long
    ): List<AgentKycEntity>
}