package com.hypa.agent.service

import com.hypa.agent.dto.response.ServiceCategoryResponse
import com.hypa.agent.repository.ServiceCategoryRepository
import org.springframework.stereotype.Service


@Service
class ServiceCategoryService(
    private val serviceCategoryRepository: ServiceCategoryRepository
) {

    fun getAllCategories(): List<ServiceCategoryResponse> {

        return serviceCategoryRepository
            .findAll()
            .map { category ->

                ServiceCategoryResponse(
                    id = category.id!!,
                    name = category.name,
                    description = category.description,
                    iconUrl = category.iconUrl,
                    displayOrder = category.displayOrder
                )
            }
            .sortedBy { it.displayOrder }
    }
}