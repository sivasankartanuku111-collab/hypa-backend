package com.hypa.backend.quickaction.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "quick_actions")
class QuickAction(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var title: String,

    var subtitle: String? = null,

    @Column(name = "icon_url", nullable = false)
    var iconUrl: String,

    @Column(name = "action_type")
    var actionType: String,

    @Column(name = "action_value")
    var actionValue: String,

    @Column(name = "background_color")
    var backgroundColor: String,

    @Column(name = "display_order")
    var displayOrder: Int,

    @Column(name = "is_active")
    var isActive: Boolean = true,

    @Column(name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    var updatedAt: LocalDateTime = LocalDateTime.now()

)