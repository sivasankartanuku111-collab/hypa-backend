package com.hypa.backend.category.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "categories")
class Category(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var name: String,

    var description: String? = null,

    @Column(name = "image_url", nullable = false)
    var imageUrl: String,

    @Column(name = "icon_url")
    var iconUrl: String? = null,

    @Column(name = "theme_color")
    var themeColor: String,

    @Column(name = "display_order")
    var displayOrder: Int,

    @Column(name = "is_active")
    var isActive: Boolean = true,

    @Column(name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    var updatedAt: LocalDateTime = LocalDateTime.now()

)