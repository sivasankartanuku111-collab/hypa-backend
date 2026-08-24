package com.hypa.agent.controller


import com.hypa.agent.dto.banner.BannerResponse
import com.hypa.agent.dto.request.AgentOnboardingResponse
import com.hypa.agent.dto.request.AgentServiceSelectionRequest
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
import com.hypa.agent.entity.CreateKycRequest
import com.hypa.agent.service.AgentService
import com.hypa.agent.service.AgentServiceService
import com.hypa.agent.service.FileStorageService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/v1/agents")
class AgentController(
    private val agentService: AgentService
) {

    @GetMapping("/test")
    fun test(): String {
        return "AGENT SERVICE IS WORKING"
    }

    // =========================================================
    // APPROVED AGENT PROFILE
    // =========================================================

    @GetMapping("/user/{userId}")
    fun getAgentByUserId(
        @PathVariable userId: Long
    ): AgentResponse {

        return agentService.getAgentByUserId(userId)
    }

    // =========================================================
    // RECOMMENDED AGENTS
    // =========================================================

    @GetMapping("/recommended")
    fun getRecommendedAgents(
        @RequestParam(required = false)
        latitude: Double?,

        @RequestParam(required = false)
        longitude: Double?
    ): List<AgentResponse> {

        return agentService.getRecommendedAgents(
            latitude = latitude,
            longitude = longitude
        )
    }

    // =========================================================
    // NEARBY AGENTS
    // =========================================================

    @GetMapping("/nearby")
    fun getNearbyAgents(
        @RequestParam(required = false)
        latitude: Double?,

        @RequestParam(required = false)
        longitude: Double?
    ): List<AgentResponse> {

        return agentService.getNearbyAgents(
            latitude = latitude,
            longitude = longitude
        )
    }
}