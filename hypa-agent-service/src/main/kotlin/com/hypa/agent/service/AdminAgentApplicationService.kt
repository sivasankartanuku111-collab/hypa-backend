package com.hypa.agent.service

import com.hypa.agent.dto.response.AgentApplicationResponse
import com.hypa.agent.entity.AgentApplicationStatus
import com.hypa.agent.repository.AgentApplicationRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AdminAgentApplicationService(
    private val agentApplicationRepository: AgentApplicationRepository,
    private val agentService: AgentService
) {

    // =========================================================
    // GET ALL APPLICATIONS
    // =========================================================

    @Transactional(readOnly = true)
    fun getApplications(): List<AgentApplicationResponse> {

        return agentApplicationRepository
            .findAll()
            .map { toResponse(it) }
    }


    // =========================================================
    // GET APPLICATION
    // =========================================================

    @Transactional(readOnly = true)
    fun getApplication(
        applicationId: Long
    ): AgentApplicationResponse {

        val application =
            agentApplicationRepository.findById(applicationId)
                .orElseThrow {
                    IllegalArgumentException(
                        "Agent application not found: $applicationId"
                    )
                }

        return toResponse(application)
    }


    // =========================================================
    // APPROVE APPLICATION
    // =========================================================

    @Transactional
    fun approveApplication(
        applicationId: Long
    ): AgentApplicationResponse {

        val application =
            agentApplicationRepository.findById(applicationId)
                .orElseThrow {
                    IllegalArgumentException(
                        "Agent application not found: $applicationId"
                    )
                }

        if (
            application.status !=
            AgentApplicationStatus.SUBMITTED
        ) {

            throw IllegalStateException(
                "Only SUBMITTED applications can be approved. " +
                        "Current status: ${application.status}"
            )
        }

        /*
         * IMPORTANT
         *
         * This is where the actual AgentEntity
         * should eventually be created.
         *
         * We are NOT directly creating an AgentEntity
         * here yet because the existing AgentService.createAgent()
         * expects CreateAgentRequest.
         *
         * We will create a dedicated:
         *
         * agentService.createAgentFromApplication(application)
         *
         * in the next step.
         */

        val agent =
            agentService.createAgentFromApplication(
                application
            )

        application.agentId = agent.id

        application.status =
            AgentApplicationStatus.APPROVED

        application.updatedAt =
            java.time.LocalDateTime.now()

        return toResponse(
            agentApplicationRepository.save(application)
        )
    }


    // =========================================================
    // REJECT APPLICATION
    // =========================================================

    @Transactional
    fun rejectApplication(
        applicationId: Long,
        reason: String
    ): AgentApplicationResponse {

        val application =
            agentApplicationRepository.findById(applicationId)
                .orElseThrow {
                    IllegalArgumentException(
                        "Agent application not found: $applicationId"
                    )
                }

        if (
            application.status !=
            AgentApplicationStatus.SUBMITTED
        ) {

            throw IllegalStateException(
                "Only SUBMITTED applications can be rejected. " +
                        "Current status: ${application.status}"
            )
        }

        if (reason.isBlank()) {
            throw IllegalArgumentException(
                "Rejection reason cannot be empty"
            )
        }

        application.status =
            AgentApplicationStatus.REJECTED

        application.rejectionReason =
            reason

        application.updatedAt =
            java.time.LocalDateTime.now()

        return toResponse(
            agentApplicationRepository.save(application)
        )
    }


    // =========================================================
    // RESPONSE MAPPER
    // =========================================================

    private fun toResponse(
        application:
        com.hypa.agent.entity.AgentApplicationEntity
    ): AgentApplicationResponse {

        return AgentApplicationResponse(

            applicationId = application.id!!,

            userId = application.userId,

            status = application.status,

            fullName = application.fullName,

            mobileNumber = application.mobileNumber,

            email = application.email,

            isPersonalInfoCompleted =
                application.fullName.isNotBlank() &&
                        application.mobileNumber.isNotBlank()
        )
    }
}