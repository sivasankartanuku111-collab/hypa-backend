package com.hypa.backend.service.repository

import com.hypa.backend.service.entity.Service
import org.springframework.data.jpa.repository.JpaRepository

interface ServiceRepository : JpaRepository<Service, Long> {

    fun findAllByActiveTrueOrderByDisplayOrderAsc(): List<Service>

    fun findAllByFeaturedTrueAndActiveTrue(): List<Service>

    fun findAllByPopularTrueAndActiveTrue(): List<Service>

}