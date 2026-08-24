package com.hypa.backend.service.controller

import com.hypa.backend.service.dto.CreateServiceRequest
import com.hypa.backend.service.dto.ServiceResponse
import com.hypa.backend.service.dto.UpdateServiceRequest
import com.hypa.backend.service.service.ServiceService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/service")
class ServiceController(

    private val serviceService: ServiceService

) {

    @PostMapping
    fun create(
        @RequestBody request: CreateServiceRequest
    ): ServiceResponse {

        return serviceService.create(request)

    }

    @GetMapping
    fun getAll(): List<ServiceResponse> {

        return serviceService.getAll()

    }

    @GetMapping("/{id}")
    fun getById(
        @PathVariable id: Long
    ): ServiceResponse {

        return serviceService.getById(id)

    }

    @GetMapping("/featured")
    fun featured(): List<ServiceResponse> {

        return serviceService.getFeaturedServices()

    }

    @GetMapping("/popular")
    fun popular(): List<ServiceResponse> {

        return serviceService.getPopularServices()

    }

    @PutMapping("/{id}")
    fun update(

        @PathVariable id: Long,

        @RequestBody request: UpdateServiceRequest

    ): ServiceResponse {

        return serviceService.update(id, request)

    }

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Long
    ) {

        serviceService.delete(id)

    }

}