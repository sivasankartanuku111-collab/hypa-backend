package com.hypa.backend.category.repository

import com.hypa.backend.category.entity.Category
import org.springframework.data.jpa.repository.JpaRepository

interface CategoryRepository : JpaRepository<Category, Long> {

    fun findAllByIsActiveTrueOrderByDisplayOrderAsc(): List<Category>

}