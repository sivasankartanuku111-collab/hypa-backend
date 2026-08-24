package com.hypa.agent.controller

import com.hypa.agent.dto.response.SubServiceResponse
import com.hypa.agent.service.SubServiceService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/sub-services")
class SubServiceController(
    private val subServiceService: SubServiceService
) {

    @GetMapping
    fun getSubServicesByService(
        @RequestParam serviceId: Long
    ): List<SubServiceResponse> {

        return subServiceService.getSubServicesByService(
            serviceId
        )
    }
}