package com.hypa.backend.category.service

import com.hypa.backend.category.dto.CategoryResponse
import com.hypa.backend.category.dto.CreateCategoryRequest
import com.hypa.backend.category.dto.UpdateCategoryRequest

interface CategoryService {

    fun create(
        request: CreateCategoryRequest
    ): CategoryResponse

    fun getAll(): List<CategoryResponse>

    fun getById(id: Long): CategoryResponse

    fun update(
        id: Long,
        request: UpdateCategoryRequest
    ): CategoryResponse

    fun delete(id: Long)

}