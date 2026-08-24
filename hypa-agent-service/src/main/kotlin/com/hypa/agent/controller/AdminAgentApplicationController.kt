package com.hypa.agent.controller


import com.hypa.agent.dto.response.AgentApplicationResponse
import com.hypa.agent.service.AdminAgentApplicationService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/admin/agent-applications")
class AdminAgentApplicationController(
    private val adminAgentApplicationService: AdminAgentApplicationService
) {

    // =========================================================
    // GET ALL APPLICATIONS
    // ========================================================

    @GetMapping
    fun getApplications(): List<AgentApplicationResponse> {

        return adminAgentApplicationService.getApplications()
    }


    // =========================================================
    // GET APPLICATION DETAILS
    // =========================================================

    @GetMapping("/{id}")
    fun getApplication(
        @PathVariable id: Long
    ): AgentApplicationResponse {

        return adminAgentApplicationService.getApplication(
            applicationId = id
        )
    }


    // =========================================================
    // APPROVE APPLICATION
    // =========================================================

    @PostMapping("/{id}/approve")
    fun approveApplication(
        @PathVariable id: Long
    ): AgentApplicationResponse {

        return adminAgentApplicationService.approveApplication(
            applicationId = id
        )
    }


    // =========================================================
    // REJECT APPLICATION
    // =========================================================

    @PostMapping("/{id}/reject")
    fun rejectApplication(
        @PathVariable id: Long,

        @RequestParam
        reason: String
    ): AgentApplicationResponse {

        return adminAgentApplicationService.rejectApplication(
            applicationId = id,
            reason = reason
        )
    }
}