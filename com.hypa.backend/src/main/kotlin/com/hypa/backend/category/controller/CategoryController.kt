package com.hypa.backend.category.controller

import com.hypa.backend.category.dto.CategoryResponse
import com.hypa.backend.category.dto.CreateCategoryRequest
import com.hypa.backend.category.dto.UpdateCategoryRequest
import com.hypa.backend.category.service.CategoryService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/category")
class CategoryController(

    private val categoryService: CategoryService

) {

    @PostMapping
    fun create(

        @RequestBody request: CreateCategoryRequest

    ): CategoryResponse {

        return categoryService.create(request)

    }

    @GetMapping
    fun getAll(): List<CategoryResponse> {

        return categoryService.getAll()

    }

    @GetMapping("/{id}")
    fun getById(

        @PathVariable id: Long

    ): CategoryResponse {

        return categoryService.getById(id)

    }

    @PutMapping("/{id}")
    fun update(

        @PathVariable id: Long,

        @RequestBody request: UpdateCategoryRequest

    ): CategoryResponse {

        return categoryService.update(id, request)

    }

    @DeleteMapping("/{id}")
    fun delete(

        @PathVariable id: Long

    ) {

        categoryService.delete(id)

    }

}