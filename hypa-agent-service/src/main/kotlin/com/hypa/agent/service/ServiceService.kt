package com.hypa.agent.service

import com.hypa.agent.dto.response.ServiceResponse
import com.hypa.agent.repository.ServiceRepository
import org.springframework.stereotype.Service

@Service
class ServiceService(
    private val serviceRepository: ServiceRepository
) {

    fun getServicesByCategory(
        categoryId: Long
    ): List<ServiceResponse> {

        return serviceRepository
            .findByCategoryIdAndIsActiveTrueOrderByDisplayOrderAsc(
                categoryId
            )
            .map { service ->

                ServiceResponse(
                    id = service.id!!,
                    categoryId = service.category.id!!,
                    name = service.name,
                    description = service.description,
                    iconUrl = service.iconUrl,
                    displayOrder = service.displayOrder
                )
            }
    }
}