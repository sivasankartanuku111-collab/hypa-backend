package com.hypa.agent.service

import com.hypa.agent.dto.response.SubServiceResponse
import com.hypa.agent.repository.SubServiceRepository
import org.springframework.stereotype.Service

@Service
class SubServiceService(
    private val subServiceRepository: SubServiceRepository
) {

    fun getSubServicesByService(
        serviceId: Long
    ): List<SubServiceResponse> {

        return subServiceRepository
            .findByServiceIdAndIsActiveTrueOrderByDisplayOrderAsc(
                serviceId
            )
            .map { subService ->

                SubServiceResponse(
                    id = subService.id!!,
                    serviceId = subService.service.id!!,
                    name = subService.name,
                    description = subService.description,
                    iconUrl = subService.iconUrl,
                    displayOrder = subService.displayOrder
                )
            }
    }
}