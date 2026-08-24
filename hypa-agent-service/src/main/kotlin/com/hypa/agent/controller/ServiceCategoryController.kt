package com.hypa.agent.controller


import com.hypa.agent.dto.response.ServiceCategoryResponse
import com.hypa.agent.service.ServiceCategoryService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/service-categories")
class ServiceCategoryController(
    private val serviceCategoryService: ServiceCategoryService
) {

    @GetMapping
    fun getAllCategories(): List<ServiceCategoryResponse> {
        return serviceCategoryService.getAllCategories()
    }


}

