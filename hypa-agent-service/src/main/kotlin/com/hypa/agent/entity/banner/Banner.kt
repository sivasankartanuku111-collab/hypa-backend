package com.hypa.agent.entity.banner

import jakarta.persistence.*
import java.time.LocalDateTime

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "banners")
class Banner(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "title")
    var title: String,

    @Column(name = "description")
    var description: String? = null,

    @Column(name = "image_url")
    var imageUrl: String,

    @Column(name = "action_type")
    var actionType: String? = null,

    @Column(name = "action_id")
    var actionId: String? = null,

    @Column(name = "action_value")
    var actionValue: String? = null,

    @Column(name = "display_order")
    var displayOrder: Int,

    @Column(name = "is_active")
    var isActive: Boolean = true
)