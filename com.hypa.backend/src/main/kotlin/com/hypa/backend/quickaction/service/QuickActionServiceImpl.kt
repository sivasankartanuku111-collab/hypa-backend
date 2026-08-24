package com.hypa.backend.quickaction.service

import com.hypa.backend.quickaction.dto.CreateQuickActionRequest
import com.hypa.backend.quickaction.dto.QuickActionResponse
import com.hypa.backend.quickaction.dto.UpdateQuickActionRequest
import com.hypa.backend.quickaction.entity.QuickAction
import com.hypa.backend.quickaction.mapper.toResponse
import com.hypa.backend.quickaction.repository.QuickActionRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class QuickActionServiceImpl(
    private val repository: QuickActionRepository
) : QuickActionService {

    override fun create(
        request: CreateQuickActionRequest
    ): QuickActionResponse {

        val quickAction = QuickAction(

            title = request.title,

            subtitle = request.subtitle,

            iconUrl = request.iconUrl,

            actionType = request.actionType,

            actionValue = request.actionValue,

            backgroundColor = request.backgroundColor,

            displayOrder = request.displayOrder

        )

        return repository.save(quickAction).toResponse()
    }

    override fun getAll(): List<QuickActionResponse> {

        return repository
            .findAllByIsActiveTrueOrderByDisplayOrderAsc()
            .map { it.toResponse() }

    }

    override fun getById(id: Long): QuickActionResponse {

        val quickAction = repository.findById(id)
            .orElseThrow {
                RuntimeException("Quick Action not found")
            }

        return quickAction.toResponse()

    }

    override fun update(
        id: Long,
        request: UpdateQuickActionRequest
    ): QuickActionResponse {

        val quickAction = repository.findById(id)
            .orElseThrow {
                RuntimeException("Quick Action not found")
            }

        quickAction.title = request.title
        quickAction.subtitle = request.subtitle
        quickAction.iconUrl = request.iconUrl
        quickAction.actionType = request.actionType
        quickAction.actionValue = request.actionValue
        quickAction.backgroundColor = request.backgroundColor
        quickAction.displayOrder = request.displayOrder
        quickAction.isActive = request.isActive
        quickAction.updatedAt = LocalDateTime.now()

        return repository.save(quickAction).toResponse()
    }

    override fun delete(id: Long) {

        if (!repository.existsById(id)) {
            throw RuntimeException("Quick Action not found")
        }

        repository.deleteById(id)
    }
}