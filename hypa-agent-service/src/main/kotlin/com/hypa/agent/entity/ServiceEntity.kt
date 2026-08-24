package com.hypa.agent.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(
    name = "services",
    indexes = [
        Index(
            name = "idx_services_category",
            columnList = "category_id"
        ),
        Index(
            name = "idx_services_active",
            columnList = "is_active"
        )
    ]
)
class ServiceEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "category_id",
        nullable = false
    )
    var category: ServiceCategoryEntity,

    @Column(
        nullable = false,
        length = 100
    )
    var name: String,

    @Column(length = 500)
    var description: String? = null,

    @Column(name = "icon_url", length = 500)
    var iconUrl: String? = null,

    @Column(name = "is_active", nullable = false)
    var isActive: Boolean = true,

    @Column(name = "display_order")
    var displayOrder: Int = 0,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at", nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()

)