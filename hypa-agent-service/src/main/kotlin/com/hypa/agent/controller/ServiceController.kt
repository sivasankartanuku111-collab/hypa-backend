package com.hypa.agent.controller

import com.hypa.agent.dto.response.ServiceResponse
import com.hypa.agent.service.ServiceService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/services")
class ServiceController(
    private val serviceService: ServiceService
) {

    @GetMapping
    fun getServicesByCategory(
        @RequestParam categoryId: Long
    ): List<ServiceResponse> {

        return serviceService.getServicesByCategory(
            categoryId
        )
    }
}