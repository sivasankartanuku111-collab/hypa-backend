package com.hypa.backend.category.service

import com.hypa.backend.category.dto.CategoryResponse
import com.hypa.backend.category.dto.CreateCategoryRequest
import com.hypa.backend.category.dto.UpdateCategoryRequest
import com.hypa.backend.category.entity.Category
import com.hypa.backend.category.mapper.toResponse
import com.hypa.backend.category.repository.CategoryRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class CategoryServiceImpl(

    private val repository: CategoryRepository

) : CategoryService {

    override fun create(
        request: CreateCategoryRequest
    ): CategoryResponse {

        val category = Category(

            name = request.name,

            description = request.description,

            imageUrl = request.imageUrl,

            iconUrl = request.iconUrl,

            themeColor = request.themeColor,

            displayOrder = request.displayOrder

        )

        return repository.save(category).toResponse()

    }

    override fun getAll(): List<CategoryResponse> {

        return repository
            .findAllByIsActiveTrueOrderByDisplayOrderAsc()
            .map { it.toResponse() }

    }

    override fun getById(
        id: Long
    ): CategoryResponse {

        val category = repository.findById(id)
            .orElseThrow {

                RuntimeException("Category not found")

            }

        return category.toResponse()

    }

    override fun update(

        id: Long,

        request: UpdateCategoryRequest

    ): CategoryResponse {

        val category = repository.findById(id)
            .orElseThrow {

                RuntimeException("Category not found")

            }

        category.name = request.name
        category.description = request.description
        category.imageUrl = request.imageUrl
        category.iconUrl = request.iconUrl
        category.themeColor = request.themeColor
        category.displayOrder = request.displayOrder
        category.isActive = request.isActive
        category.updatedAt = LocalDateTime.now()

        return repository.save(category).toResponse()

    }

    override fun delete(
        id: Long
    ) {

        if (!repository.existsById(id)) {

            throw RuntimeException("Category not found")

        }

        repository.deleteById(id)

    }

}