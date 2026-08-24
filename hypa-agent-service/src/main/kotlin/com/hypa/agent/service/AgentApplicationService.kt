package com.hypa.agent.service

import com.hypa.agent.dto.UpdateLocationRequest
import com.hypa.agent.dto.request.*
import com.hypa.agent.dto.response.*
import com.hypa.agent.entity.AgentApplicationEntity
import com.hypa.agent.entity.AgentApplicationLocationEntity
import com.hypa.agent.entity.AgentApplicationStatus
import com.hypa.agent.entity.AgentAvailabilityEntity
import com.hypa.agent.entity.AgentEducationEntity
import com.hypa.agent.entity.AgentKycEntity
import com.hypa.agent.entity.AgentSkillEntity
import com.hypa.agent.entity.CreateKycRequest
import com.hypa.agent.entity.KycVerificationStatus
import com.hypa.agent.repository.AgentApplicationLocationRepository
import com.hypa.agent.repository.AgentApplicationRepository
import com.hypa.agent.repository.AgentAvailabilityRepository
import com.hypa.agent.repository.AgentEducationRepository
import com.hypa.agent.repository.AgentKycRepository
import com.hypa.agent.repository.AgentSkillRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class AgentApplicationService(
    private val agentApplicationRepository: AgentApplicationRepository,
    private val agentEducationRepository: AgentEducationRepository,
    private val agentSkillRepository: AgentSkillRepository,
    private val agentKycRepository: AgentKycRepository,
    private val agentAvailabilityRepository: AgentAvailabilityRepository,
    private val agentApplicationLocationRepository: AgentApplicationLocationRepository
) {

    // =========================================================
    // CREATE APPLICATION
    // =========================================================

    @Transactional
    fun createApplication(
        userId: Long,
        request: UpdatePersonalInfoRequest
    ): AgentApplicationResponse {

        val existingApplication =
            agentApplicationRepository.findByUserIdAndStatus(
                userId = userId,
                status = AgentApplicationStatus.DRAFT
            )

        if (existingApplication != null) {
            throw IllegalStateException(
                "Draft application already exists for user: $userId"
            )
        }

        val application = AgentApplicationEntity(

            userId = userId,

            fullName = request.fullName,
            mobileNumber = request.mobileNumber,
            email = request.email,
            gender = request.gender,
            dateOfBirth = request.dateOfBirth,
            address = request.address,
            city = request.city,
            state = request.state,
            pincode = request.pincode,
            bio = request.bio,
            experienceYears = request.experienceYears,

            status = AgentApplicationStatus.DRAFT
        )

        val saved =
            agentApplicationRepository.save(application)

        return toResponse(saved)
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
    // UPDATE PERSONAL INFORMATION
    // =========================================================

    @Transactional
    fun updatePersonalInfo(
        applicationId: Long,
        request: UpdatePersonalInfoRequest
    ): AgentApplicationResponse {

        val application = getApplicationEntity(applicationId)

        validateEditable(application)

        application.fullName = request.fullName
        application.mobileNumber = request.mobileNumber
        application.email = request.email
        application.gender = request.gender
        application.dateOfBirth = request.dateOfBirth
        application.address = request.address
        application.city = request.city
        application.state = request.state
        application.pincode = request.pincode
        application.bio = request.bio
        application.experienceYears = request.experienceYears

        application.updatedAt =
            java.time.LocalDateTime.now()

        return toResponse(
            agentApplicationRepository.save(application)
        )
    }


    // =========================================================
    // SERVICES
    // =========================================================

    @Transactional
    fun updateServices(
        applicationId: Long,
        request: AgentServiceSelectionRequest
    ): AgentApplicationResponse {

        /*
         * We will implement application service/sub-service
         * persistence here next.
         *
         * IMPORTANT:
         * Do NOT call AgentServiceService here.
         *
         * AgentServiceService works with AgentEntity.
         * This application does not have an AgentEntity yet.
         */

        val application = getApplicationEntity(applicationId)

        validateEditable(application)

        // TODO:
        // Save selected services/sub-services
        // against applicationId.

        application.updatedAt =
            java.time.LocalDateTime.now()

        return toResponse(
            agentApplicationRepository.save(application)
        )
    }


    // =========================================================
    // EDUCATION
    // =========================================================

    @Transactional
    fun addEducation(
        applicationId: Long,
        request: CreateEducationRequest
    ): AgentEducationResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        val education = AgentEducationEntity(

            application = application,

            qualification =
                request.qualification,

            institutionName =
                request.institutionName,

            fieldOfStudy =
                request.fieldOfStudy,

            startYear =
                request.startYear,

            endYear =
                request.endYear,

            description =
                request.description,

            certificateUrl =
                request.certificateUrl
        )

        val saved =
            agentEducationRepository.save(education)

        return AgentEducationResponse(
            id = saved.id!!,
            applicationId = application.id!!,
            qualification = saved.qualification,
            institutionName = saved.institutionName,
            fieldOfStudy = saved.fieldOfStudy,
            startYear = saved.startYear,
            endYear = saved.endYear,
            description = saved.description,
            certificateUrl = saved.certificateUrl
        )
    }

    // =========================================================
    // SKILLS
    // =========================================================

    @Transactional
    fun addSkill(
        applicationId: Long,
        request: CreateSkillRequest
    ): AgentSkillResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        if (
            agentSkillRepository.existsByApplicationIdAndSkillName(
                applicationId = applicationId,
                skillName = request.skillName
            )
        ) {
            throw RuntimeException(
                "Skill already exists for this application"
            )
        }

        val skill = AgentSkillEntity(

            application = application,

            skillName = request.skillName,

            skillLevel = request.skillLevel,

            experienceYears = request.experienceYears,

            description = request.description
        )

        val saved =
            agentSkillRepository.save(skill)

        return AgentSkillResponse(
            id = saved.id!!,
            applicationId = application.id!!,
            skillName = saved.skillName,
            skillLevel = saved.skillLevel,
            experienceYears = saved.experienceYears,
            description = saved.description
        )
    }


    // =========================================================
    // KYC
    // =========================================================
    @Transactional
    fun createKyc(
        applicationId: Long,
        request: CreateKycRequest
    ): AgentKycResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        if (
            agentKycRepository.existsByApplicationId(
                applicationId
            )
        ) {
            throw RuntimeException(
                "KYC already exists for this application"
            )
        }

        val kyc = AgentKycEntity(

            application = application,

            documentType =
                request.documentType,

            documentNumber =
                request.documentNumber,

            verificationStatus =
                KycVerificationStatus.PENDING
        )

        val saved =
            agentKycRepository.save(kyc)

        return AgentKycResponse(

            id = saved.id!!,

            applicationId =
                application.id!!,

            documentType =
                saved.documentType,

            documentNumber =
                saved.documentNumber,

            documentFrontUrl =
                saved.documentFrontUrl,

            documentBackUrl =
                saved.documentBackUrl,

            selfieUrl =
                saved.selfieUrl,

            verificationStatus =
                saved.verificationStatus,

            rejectionReason =
                saved.rejectionReason
        )
    }


    // =========================================================
    // KYC DOCUMENTS
    // =========================================================

    @Transactional
    fun updateKycDocumentFront(
        applicationId: Long,
        fileUrl: String
    ): AgentKycResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        val kyc = agentKycRepository
            .findByApplicationId(applicationId)
            .orElseThrow {
                RuntimeException(
                    "KYC record not found for application: $applicationId"
                )
            }

        kyc.documentFrontUrl = fileUrl
        kyc.updatedAt = LocalDateTime.now()

        val savedKyc =
            agentKycRepository.save(kyc)

        return AgentKycResponse(
            id = savedKyc.id!!,
            applicationId = application.id!!,
            documentType = savedKyc.documentType,
            documentNumber = savedKyc.documentNumber,
            documentFrontUrl = savedKyc.documentFrontUrl,
            documentBackUrl = savedKyc.documentBackUrl,
            selfieUrl = savedKyc.selfieUrl,
            verificationStatus = savedKyc.verificationStatus,
            rejectionReason = savedKyc.rejectionReason
        )
    }

    @Transactional
    fun updateKycDocumentBack(
        applicationId: Long,
        fileUrl: String
    ): AgentKycResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        val kyc = agentKycRepository
            .findByApplicationId(applicationId)
            .orElseThrow {
                RuntimeException(
                    "KYC record not found for application: $applicationId"
                )
            }

        kyc.documentBackUrl = fileUrl
        kyc.updatedAt = LocalDateTime.now()

        val savedKyc =
            agentKycRepository.save(kyc)

        return AgentKycResponse(
            id = savedKyc.id!!,
            applicationId = application.id!!,
            documentType = savedKyc.documentType,
            documentNumber = savedKyc.documentNumber,
            documentFrontUrl = savedKyc.documentFrontUrl,
            documentBackUrl = savedKyc.documentBackUrl,
            selfieUrl = savedKyc.selfieUrl,
            verificationStatus = savedKyc.verificationStatus,
            rejectionReason = savedKyc.rejectionReason
        )
    }


    @Transactional
    fun updateKycSelfie(
        applicationId: Long,
        fileUrl: String
    ): AgentKycResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        val kyc = agentKycRepository
            .findByApplicationId(applicationId)
            .orElseThrow {
                RuntimeException(
                    "KYC record not found for application: $applicationId"
                )
            }

        kyc.selfieUrl = fileUrl
        kyc.updatedAt = LocalDateTime.now()

        val savedKyc =
            agentKycRepository.save(kyc)

        return AgentKycResponse(
            id = savedKyc.id!!,
            applicationId = application.id!!,
            documentType = savedKyc.documentType,
            documentNumber = savedKyc.documentNumber,
            documentFrontUrl = savedKyc.documentFrontUrl,
            documentBackUrl = savedKyc.documentBackUrl,
            selfieUrl = savedKyc.selfieUrl,
            verificationStatus = savedKyc.verificationStatus,
            rejectionReason = savedKyc.rejectionReason
        )
    }

    // =========================================================
    // SUBMIT APPLICATION
    // =========================================================

    @Transactional
    fun submitApplication(
        applicationId: Long
    ): AgentApplicationResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        // =========================================================
        // 1. PERSONAL INFORMATION
        // =========================================================

        // =========================================================
        // 5. AVAILABILITY
        // =========================================================

        if (!agentAvailabilityRepository
                .existsByApplicationId(applicationId)
        ) {
            throw IllegalStateException(
                "Please complete availability before submitting"
            )
        }

        // =========================================================
        // 6. LOCATION
        // =========================================================

        if (!agentApplicationLocationRepository
                .existsByApplicationId(applicationId)
        ) {
            throw IllegalStateException(
                "Please provide your location before submitting"
            )
        }

        // =========================================================
        // 7. KYC
        // =========================================================

        val kyc =
            agentKycRepository
                .findByApplicationId(applicationId)
                .orElseThrow {
                    IllegalStateException(
                        "Please complete KYC before submitting"
                    )
                }

        // =========================================================
        // 8. KYC DOCUMENTS
        // =========================================================

        if (kyc.documentFrontUrl.isNullOrBlank()) {
            throw IllegalStateException(
                "Please upload the front document before submitting"
            )
        }

        if (kyc.documentBackUrl.isNullOrBlank()) {
            throw IllegalStateException(
                "Please upload the back document before submitting"
            )
        }

        if (kyc.selfieUrl.isNullOrBlank()) {
            throw IllegalStateException(
                "Please upload the selfie before submitting"
            )
        }

        // =========================================================
        // 9. CHANGE STATUS
        // =========================================================

        application.status =
            AgentApplicationStatus.SUBMITTED

        application.updatedAt =
            LocalDateTime.now()

        val savedApplication =
            agentApplicationRepository.save(application)

        return toResponse(savedApplication)
    }


    // =========================================================
    // INTERNAL HELPERS
    // =========================================================

    private fun getApplicationEntity(
        applicationId: Long
    ): AgentApplicationEntity {

        return agentApplicationRepository.findById(applicationId)
            .orElseThrow {
                IllegalArgumentException(
                    "Agent application not found: $applicationId"
                )
            }
    }


    private fun validateEditable(
        application: AgentApplicationEntity
    ) {

        if (
            application.status != AgentApplicationStatus.DRAFT &&
            application.status != AgentApplicationStatus.REJECTED
        ) {

            throw IllegalStateException(
                "Application cannot be modified in status: " +
                        application.status
            )
        }
    }


    private fun toResponse(
        application: AgentApplicationEntity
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

    @Transactional
    fun updateAvailability(
        applicationId: Long,
        request: CreateAvailabilityRequest
    ): AgentApplicationResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        val availability =
            agentAvailabilityRepository
                .findByApplicationId(applicationId)
                .orElseGet {

                    AgentAvailabilityEntity(
                        application = application
                    )
                }

        availability.isAvailable =
            request.isAvailable

        availability.availableDays =
            request.days.joinToString(",")

        availability.availableFrom =
            request.startTime

        availability.availableTo =
            request.endTime

        availability.updatedAt =
            LocalDateTime.now()

        agentAvailabilityRepository.save(
            availability
        )

        return toResponse(application)
    }

    @Transactional
    fun updateLocation(
        applicationId: Long,
        request: UpdateLocationRequest
    ): AgentApplicationResponse {

        val application =
            getApplicationEntity(applicationId)

        validateEditable(application)

        val location =
            agentApplicationLocationRepository
                .findByApplicationId(applicationId)
                .orElseGet {

                    AgentApplicationLocationEntity(
                        application = application,
                        latitude = request.latitude,
                        longitude = request.longitude
                    )
                }

        location.latitude =
            request.latitude

        location.longitude =
            request.longitude

        location.address =
            request.address

        location.city =
            request.city

        location.state =
            request.state

        location.pincode =
            request.pincode

        location.updatedAt =
            LocalDateTime.now()

        agentApplicationLocationRepository.save(
            location
        )

        return toResponse(application)
    }
}