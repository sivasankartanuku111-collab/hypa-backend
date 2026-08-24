package com.hypa.backend.service.service

import com.hypa.backend.category.repository.CategoryRepository
import com.hypa.backend.service.dto.CreateServiceRequest
import com.hypa.backend.service.dto.ServiceResponse
import com.hypa.backend.service.dto.UpdateServiceRequest
import com.hypa.backend.service.entity.Service
import com.hypa.backend.service.mapper.toResponse
import com.hypa.backend.service.repository.ServiceRepository
import java.time.LocalDateTime

@org.springframework.stereotype.Service
class ServiceServiceImpl(

    private val repository: ServiceRepository,

    private val categoryRepository: CategoryRepository

) : ServiceService {

    override fun create(
        request: CreateServiceRequest
    ): ServiceResponse {

        val category = categoryRepository.findById(request.categoryId)
            .orElseThrow {
                RuntimeException("Category not found")
            }

        val service = Service(

            category = category,

            name = request.name,

            shortDescription = request.shortDescription,

            description = request.description,

            thumbnailUrl = request.thumbnailUrl,

            startingPrice = request.startingPrice,

            durationMinutes = request.durationMinutes,

            featured = request.featured,

            popular = request.popular,

            displayOrder = request.displayOrder

        )

        return repository.save(service).toResponse()

    }

    override fun getAll(): List<ServiceResponse> {

        return repository
            .findAllByActiveTrueOrderByDisplayOrderAsc()
            .map { it.toResponse() }

    }

    override fun getById(
        id: Long
    ): ServiceResponse {

        val service = repository.findById(id)
            .orElseThrow {
                RuntimeException("Service not found")
            }

        return service.toResponse()

    }

    override fun getFeaturedServices(): List<ServiceResponse> {

        return repository
            .findAllByFeaturedTrueAndActiveTrue()
            .map { it.toResponse() }

    }

    override fun getPopularServices(): List<ServiceResponse> {

        return repository
            .findAllByPopularTrueAndActiveTrue()
            .map { it.toResponse() }

    }

    override fun update(

        id: Long,

        request: UpdateServiceRequest

    ): ServiceResponse {

        val service = repository.findById(id)
            .orElseThrow {
                RuntimeException("Service not found")
            }

        val category = categoryRepository.findById(request.categoryId)
            .orElseThrow {
                RuntimeException("Category not found")
            }

        service.category = category
        service.name = request.name
        service.shortDescription = request.shortDescription
        service.description = request.description
        service.thumbnailUrl = request.thumbnailUrl
        service.startingPrice = request.startingPrice
        service.durationMinutes = request.durationMinutes
        service.featured = request.featured
        service.popular = request.popular
        service.active = request.active
        service.displayOrder = request.displayOrder
        service.updatedAt = LocalDateTime.now()

        return repository.save(service).toResponse()

    }

    override fun delete(id: Long) {

        if (!repository.existsById(id)) {
            throw RuntimeException("Service not found")
        }

        repository.deleteById(id)

    }

}