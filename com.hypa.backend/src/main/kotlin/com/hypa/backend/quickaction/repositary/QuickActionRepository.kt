package com.hypa.backend.quickaction.repository

import com.hypa.backend.quickaction.entity.QuickAction
import org.springframework.data.jpa.repository.JpaRepository

interface QuickActionRepository : JpaRepository<QuickAction, Long> {

    fun findAllByIsActiveTrueOrderByDisplayOrderAsc(): List<QuickAction>

}