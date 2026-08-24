package com.hypa.agent.controller

import com.hypa.agent.dto.UpdateLocationRequest
import com.hypa.agent.dto.request.AgentServiceSelectionRequest
import com.hypa.agent.dto.request.CreateAvailabilityRequest
import com.hypa.agent.dto.request.CreateEducationRequest
import com.hypa.agent.dto.request.CreateSkillRequest
import com.hypa.agent.dto.request.UpdatePersonalInfoRequest
import com.hypa.agent.dto.response.AgentApplicationResponse
import com.hypa.agent.dto.response.AgentEducationResponse
import com.hypa.agent.dto.response.AgentKycResponse
import com.hypa.agent.dto.response.AgentSkillResponse
import com.hypa.agent.entity.AgentApplicationEntity
import com.hypa.agent.entity.CreateKycRequest
import com.hypa.agent.service.AgentApplicationService
import com.hypa.agent.service.FileStorageService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile


@RestController
@RequestMapping("/api/v1/agent-applications")
class AgentApplicationController(
    private val agentApplicationService: AgentApplicationService,
    private val fileStorageService: FileStorageService
) {

    // =========================================================
    // CREATE APPLICATION
    // =========================================================

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createApplication(
        @RequestHeader("X-User-Id")
        userId: Long,

        @Valid
        @RequestBody
        request: UpdatePersonalInfoRequest
    ): AgentApplicationResponse {

        return agentApplicationService.createApplication(
            userId = userId,
            request = request
        )
    }


    // =========================================================
    // GET APPLICATION
    // Used to resume onboarding
    // =========================================================

    @GetMapping("/{id}")
    fun getApplication(
        @PathVariable id: Long
    ): AgentApplicationResponse {

        return agentApplicationService.getApplication(id)
    }


    // =========================================================
    // PERSONAL INFORMATION
    // =========================================================

    @PutMapping("/{id}/personal-info")
    fun updatePersonalInfo(
        @PathVariable id: Long,

        @Valid
        @RequestBody
        request: UpdatePersonalInfoRequest
    ): AgentApplicationResponse {

        return agentApplicationService.updatePersonalInfo(
            applicationId = id,
            request = request
        )
    }


    // =========================================================
    // SERVICES + SUB-SERVICES
    // =========================================================

    @PutMapping("/{id}/services")
    fun updateServices(
        @PathVariable id: Long,

        @Valid
        @RequestBody
        request: AgentServiceSelectionRequest
    ): AgentApplicationResponse {

        return agentApplicationService.updateServices(
            applicationId = id,
            request = request
        )
    }


    // =========================================================
    // EDUCATION
    // =========================================================

    @PostMapping("/{id}/education")
    @ResponseStatus(HttpStatus.CREATED)
    fun addEducation(
        @PathVariable id: Long,

        @Valid
        @RequestBody
        request: CreateEducationRequest
    ): AgentEducationResponse {

        return agentApplicationService.addEducation(
            applicationId = id,
            request = request
        )
    }


    // =========================================================
    // SKILLS
    // =========================================================

    @PostMapping("/{id}/skills")
    @ResponseStatus(HttpStatus.CREATED)
    fun addSkill(
        @PathVariable id: Long,

        @Valid
        @RequestBody
        request: CreateSkillRequest
    ): AgentSkillResponse {

        return agentApplicationService.addSkill(
            applicationId = id,
            request = request
        )
    }


    // =========================================================
    // KYC
    // =========================================================

    @PostMapping("/{id}/kyc")
    @ResponseStatus(HttpStatus.CREATED)
    fun createKyc(
        @PathVariable id: Long,

        @Valid
        @RequestBody
        request: CreateKycRequest
    ): AgentKycResponse {

        return agentApplicationService.createKyc(
            applicationId = id,
            request = request
        )
    }


    // =========================================================
    // KYC DOCUMENT - FRONT
    // =========================================================

    @PostMapping(
        "/{id}/kyc/document/front",
        consumes = ["multipart/form-data"]
    )
    fun uploadKycDocumentFront(
        @PathVariable id: Long,

        @RequestParam("file")
        file: MultipartFile
    ): AgentKycResponse {

        val fileUrl = fileStorageService.store(
            file = file,
            folder = "kyc-front"
        )

        return agentApplicationService.updateKycDocumentFront(
            applicationId = id,
            fileUrl = fileUrl
        )
    }


    // =========================================================
    // KYC DOCUMENT - BACK
    // =========================================================

    @PostMapping(
        "/{id}/kyc/document/back",
        consumes = ["multipart/form-data"]
    )
    fun uploadKycDocumentBack(
        @PathVariable id: Long,

        @RequestParam("file")
        file: MultipartFile
    ): AgentKycResponse {

        val fileUrl = fileStorageService.store(
            file = file,
            folder = "kyc-back"
        )

        return agentApplicationService.updateKycDocumentBack(
            applicationId = id,
            fileUrl = fileUrl
        )
    }


    // =========================================================
    // KYC SELFIE
    // =========================================================

    @PostMapping(
        "/{id}/kyc/selfie",
        consumes = ["multipart/form-data"]
    )
    fun uploadKycSelfie(
        @PathVariable id: Long,

        @RequestParam("file")
        file: MultipartFile
    ): AgentKycResponse {

        val fileUrl = fileStorageService.store(
            file = file,
            folder = "kyc-selfie"
        )

        return agentApplicationService.updateKycSelfie(
            applicationId = id,
            fileUrl = fileUrl
        )
    }


    // =========================================================
    // SUBMIT APPLICATION
    // =========================================================

    @PostMapping("/{id}/submit")
    fun submitApplication(
        @PathVariable id: Long
    ): AgentApplicationResponse {

        return agentApplicationService.submitApplication(
            applicationId = id
        )
    }

    @PutMapping("/{id}/availability")
    fun updateAvailability(
        @PathVariable id: Long,

        @Valid
        @RequestBody
        request: CreateAvailabilityRequest
    ): AgentApplicationResponse {

        return agentApplicationService.updateAvailability(
            applicationId = id,
            request = request
        )
    }

    // =========================================================
// LOCATION
// =========================================================

    @PutMapping("/{id}/location")
    fun updateLocation(
        @PathVariable id: Long,
        @Valid
        @RequestBody
        request: UpdateLocationRequest
    ): AgentApplicationResponse {

        return agentApplicationService.updateLocation(
            applicationId = id,
            request = request
        )
    }


}