package com.hypa.backend.service.service

import com.hypa.backend.service.dto.CreateServiceRequest
import com.hypa.backend.service.dto.ServiceResponse
import com.hypa.backend.service.dto.UpdateServiceRequest

interface ServiceService {

    fun create(
        request: CreateServiceRequest
    ): ServiceResponse

    fun getAll(): List<ServiceResponse>

    fun getById(id: Long): ServiceResponse

    fun getFeaturedServices(): List<ServiceResponse>

    fun getPopularServices(): List<ServiceResponse>

    fun update(
        id: Long,
        request: UpdateServiceRequest
    ): ServiceResponse

    fun delete(id: Long)

}