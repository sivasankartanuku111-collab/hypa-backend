package com.hypa.agent.repository

import com.hypa.agent.entity.AgentEducationEntity
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository



interface AgentEducationRepository :
    JpaRepository<AgentEducationEntity, Long> {

    @EntityGraph(attributePaths = ["application"])
    fun findByApplicationIdOrderByEndYearDesc(
        applicationId: Long
    ): List<AgentEducationEntity>

    fun findByIdAndApplicationId(
        id: Long,
        applicationId: Long
    ): AgentEducationEntity?
}