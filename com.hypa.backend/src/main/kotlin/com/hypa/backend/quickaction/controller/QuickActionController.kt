package com.hypa.backend.quickaction.controller

import com.hypa.backend.quickaction.dto.CreateQuickActionRequest
import com.hypa.backend.quickaction.dto.QuickActionResponse
import com.hypa.backend.quickaction.dto.UpdateQuickActionRequest
import com.hypa.backend.quickaction.service.QuickActionService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/quick-action")
class QuickActionController(

    private val quickActionService: QuickActionService

) {

    @PostMapping
    fun create(
        @RequestBody request: CreateQuickActionRequest
    ): QuickActionResponse {

        return quickActionService.create(request)

    }

    @GetMapping
    fun getAll(): List<QuickActionResponse> {

        return quickActionService.getAll()

    }

    @GetMapping("/{id}")
    fun getById(
        @PathVariable id: Long
    ): QuickActionResponse {

        return quickActionService.getById(id)

    }

    @PutMapping("/{id}")
    fun update(

        @PathVariable id: Long,

        @RequestBody request: UpdateQuickActionRequest

    ): QuickActionResponse {

        return quickActionService.update(id, request)

    }

    @DeleteMapping("/{id}")
    fun delete(

        @PathVariable id: Long

    ) {

        quickActionService.delete(id)

    }

}