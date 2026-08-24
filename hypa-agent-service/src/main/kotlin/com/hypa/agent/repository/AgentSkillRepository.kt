package com.hypa.agent.repository

import com.hypa.agent.entity.AgentSkillEntity
import org.springframework.data.jpa.repository.JpaRepository


interface AgentSkillRepository :
    JpaRepository<AgentSkillEntity, Long> {

    fun findByApplicationId(
        applicationId: Long
    ): List<AgentSkillEntity>

    fun findByIdAndApplicationId(
        id: Long,
        applicationId: Long
    ): AgentSkillEntity?

    fun existsByApplicationIdAndSkillName(
        applicationId: Long,
        skillName: String
    ): Boolean
}