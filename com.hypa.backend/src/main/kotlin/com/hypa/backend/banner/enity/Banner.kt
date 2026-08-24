package com.hypa.backend.banner.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "banners")
class Banner(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var title: String,

    var subtitle: String,

    @Column(name = "image_url")
    var imageUrl: String,

    var actionType: String,

    var actionValue: String,

    var displayOrder: Int,

    var active: Boolean = true,

    var createdAt: LocalDateTime = LocalDateTime.now(),

    var updatedAt: LocalDateTime = LocalDateTime.now()
)