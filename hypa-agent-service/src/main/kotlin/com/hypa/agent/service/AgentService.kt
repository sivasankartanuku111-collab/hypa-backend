package com.hypa.agent.service

import com.hypa.agent.dto.banner.BannerResponse
import com.hypa.agent.dto.request.AgentOnboardingResponse
import com.hypa.agent.dto.request.CreateAgentRequest
import com.hypa.agent.dto.request.CreateEducationRequest
import com.hypa.agent.dto.request.CreateSkillRequest
import com.hypa.agent.dto.request.UpdateEducationRequest
import com.hypa.agent.dto.request.UpdatePersonalInfoRequest
import com.hypa.agent.dto.request.UpdateSkillRequest
import com.hypa.agent.dto.response.AgentEducationResponse
import com.hypa.agent.dto.response.AgentKycResponse
import com.hypa.agent.dto.response.AgentResponse
import com.hypa.agent.dto.response.AgentServiceResponse
import com.hypa.agent.dto.response.AgentSkillResponse
import com.hypa.agent.dto.response.CategoryResponse
import com.hypa.agent.entity.AgentApplicationEntity
import com.hypa.agent.entity.AgentEducationEntity
import com.hypa.agent.entity.AgentEntity
import com.hypa.agent.entity.AgentKycEntity
import com.hypa.agent.entity.AgentSkillEntity
import com.hypa.agent.entity.CreateKycRequest
import com.hypa.agent.entity.KycVerificationStatus
import com.hypa.agent.entity.OnboardingStatus
import com.hypa.agent.repository.AgentEducationRepository
import com.hypa.agent.repository.AgentKycRepository
import com.hypa.agent.repository.AgentRepository
import com.hypa.agent.repository.AgentServiceRepository
import com.hypa.agent.repository.AgentSkillRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime



@Service
class AgentService(
    private val agentRepository: AgentRepository,
    private val agentServiceRepository: AgentServiceRepository
) {

    // =========================================================
    // GET APPROVED AGENT
    // =========================================================

    @Transactional(readOnly = true)
    fun getAgentByUserId(
        userId: Long
    ): AgentResponse {

        val agent = agentRepository
            .findByUserId(userId)
            .orElseThrow {
                RuntimeException(
                    "Agent profile not found for user: $userId"
                )
            }

        return toResponse(agent)
    }


    // =========================================================
    // CREATE AGENT FROM APPROVED APPLICATION
    // =========================================================

    /**
     * IMPORTANT:
     *
     * This is the ONLY place where an AgentEntity
     * is created from the onboarding application.
     *
     * This method must be called only after admin approval.
     */
    @Transactional
    fun createAgentFromApplication(
        application: AgentApplicationEntity
    ): AgentResponse {

        // -----------------------------------------------------
        // Prevent duplicate Agent
        // -----------------------------------------------------

        if (agentRepository.existsByUserId(application.userId)) {

            throw IllegalStateException(
                "Agent profile already exists for user: " +
                        application.userId
            )
        }


        // -----------------------------------------------------
        // Create actual Agent
        // -----------------------------------------------------

        val agent = AgentEntity(

            userId = application.userId,

            // Personal Information
            fullName = application.fullName,
            mobileNumber = application.mobileNumber,
            email = application.email,
            gender = application.gender,
            dateOfBirth = application.dateOfBirth,

            // Location
            address = application.address,
            city = application.city,
            state = application.state,
            pincode = application.pincode,

            // Profile
            bio = application.bio,
            experienceYears = application.experienceYears,

            // -------------------------------------------------
            // IMPORTANT
            // Agent is being created AFTER approval
            // -------------------------------------------------

            isVerified = true,

            isActive = true,

            isOnboardingCompleted = true,

            onboardingStatus = OnboardingStatus.APPROVED
        )


        val savedAgent =
            agentRepository.save(agent)


        // -----------------------------------------------------
        // TODO - migrate application data
        // -----------------------------------------------------
        //
        // Later we will migrate:
        //
        // Application Services
        //       ↓
        // Agent Services
        //
        // Application Education
        //       ↓
        // Agent Education
        //
        // Application Skills
        //       ↓
        // Agent Skills
        //
        // Application KYC
        //       ↓
        // Agent KYC
        //
        // -----------------------------------------------------


        return toResponse(savedAgent)
    }


    // =========================================================
    // GET AGENT SERVICES
    // =========================================================

    @Transactional(readOnly = true)
    fun getAgentServices(
        userId: Long
    ): List<AgentServiceResponse> {

        val agent = agentRepository
            .findByUserId(userId)
            .orElseThrow {
                RuntimeException(
                    "Agent not found for userId: $userId"
                )
            }

        return agentServiceRepository
            .findByAgentId(agent.id!!)
            .map { agentService ->

                AgentServiceResponse(

                    id = agentService.id!!,

                    agentId = agent.id!!,

                    serviceId =
                        agentService.service.id!!,

                    serviceName =
                        agentService.service.name,

                    subServiceId =
                        agentService.subService.id!!,

                    subServiceName =
                        agentService.subService.name
                )
            }
    }


    // =========================================================
    // RECOMMENDED AGENTS
    // =========================================================

    @Transactional(readOnly = true)
    fun getRecommendedAgents(
        latitude: Double?,
        longitude: Double?
    ): List<AgentResponse> {

        /*
         * Later we will implement recommendation logic.
         *
         * IMPORTANT:
         * Only APPROVED + ACTIVE agents should be returned.
         */

        return agentRepository
            .findAll()
            .filter {

                it.isActive &&
                        it.isVerified &&
                        it.onboardingStatus ==
                        OnboardingStatus.APPROVED
            }
            .map {
                toResponse(it)
            }
    }


    // =========================================================
    // NEARBY AGENTS
    // =========================================================

    @Transactional(readOnly = true)
    fun getNearbyAgents(
        latitude: Double?,
        longitude: Double?
    ): List<AgentResponse> {

        /*
         * Later we will implement actual
         * latitude/longitude distance calculation.
         *
         * For now return only approved + active agents.
         */

        return agentRepository
            .findAll()
            .filter {

                it.isActive &&
                        it.isVerified &&
                        it.onboardingStatus ==
                        OnboardingStatus.APPROVED
            }
            .map {
                toResponse(it)
            }
    }


    // =========================================================
    // AGENT RESPONSE MAPPER
    // =========================================================

    private fun toResponse(
        agent: AgentEntity
    ): AgentResponse {

        return AgentResponse(

            id = agent.id!!,

            userId = agent.userId,

            fullName = agent.fullName,

            mobileNumber = agent.mobileNumber,

            email = agent.email,

            gender = agent.gender,

            dateOfBirth = agent.dateOfBirth,

            address = agent.address,

            city = agent.city,

            state = agent.state,

            pincode = agent.pincode,

            bio = agent.bio,

            profileImage = agent.profileImage,

            experienceYears = agent.experienceYears,

            isVerified = agent.isVerified,

            isActive = agent.isActive,

            isOnboardingCompleted =
                agent.isOnboardingCompleted,

            onboardingStatus =
                agent.onboardingStatus.name
        )
    }
}