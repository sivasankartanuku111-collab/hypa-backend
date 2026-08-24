package com.hypa.backend.service.entity

import com.hypa.backend.category.entity.Category
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "services")
class Service(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    var category: Category,

    @Column(nullable = false)
    var name: String,

    @Column(name = "short_description")
    var shortDescription: String? = null,

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    @Column(name = "thumbnail_url")
    var thumbnailUrl: String,

    @Column(name = "starting_price")
    var startingPrice: BigDecimal,

    @Column(name = "duration_minutes")
    var durationMinutes: Int,

    var rating: Double = 5.0,

    @Column(name = "total_reviews")
    var totalReviews: Int = 0,

    var featured: Boolean = false,

    var popular: Boolean = false,

    var active: Boolean = true,

    @Column(name = "display_order")
    var displayOrder: Int,

    @Column(name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    var updatedAt: LocalDateTime = LocalDateTime.now()

)