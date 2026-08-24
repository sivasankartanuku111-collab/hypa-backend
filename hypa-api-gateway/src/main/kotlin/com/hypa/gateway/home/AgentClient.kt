package com.hypa.gateway.home

import com.hypa.gateway.config.FeignSecurityConfig
import com.hypa.gateway.home.dto.AgentResponse
import com.hypa.gateway.home.dto.BannerResponse
import com.hypa.gateway.home.dto.CategoryResponse
import com.hypa.gateway.home.dto.ServiceCategoryResponse
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam



@FeignClient(
    name = "AGENT-SERVICE",
    configuration = [FeignSecurityConfig::class]
)
interface AgentClient {

    @GetMapping("/api/v1/agents/recommended")
    fun getRecommendedAgents(
        @RequestParam("latitude") latitude: Double?,
        @RequestParam("longitude") longitude: Double?
    ): List<AgentResponse>

    @GetMapping("/api/v1/agents/nearby")
    fun getNearbyAgents(
        @RequestParam("latitude") latitude: Double?,
        @RequestParam("longitude") longitude: Double?
    ): List<AgentResponse>


    @GetMapping("/api/v1/service-categories")
    fun getCategories(): List<ServiceCategoryResponse>

    @GetMapping("/api/v1/banners")
    fun getBanners(): List<BannerResponse>

}