
package com.hypa.backend.quickaction.service

import com.hypa.backend.quickaction.dto.CreateQuickActionRequest
import com.hypa.backend.quickaction.dto.QuickActionResponse
import com.hypa.backend.quickaction.dto.UpdateQuickActionRequest

interface QuickActionService {

    fun create(request: CreateQuickActionRequest): QuickActionResponse

    fun getAll(): List<QuickActionResponse>

    fun getById(id: Long): QuickActionResponse

    fun update(
        id: Long,
        request: UpdateQuickActionRequest
    ): QuickActionResponse

    fun delete(id: Long)

}