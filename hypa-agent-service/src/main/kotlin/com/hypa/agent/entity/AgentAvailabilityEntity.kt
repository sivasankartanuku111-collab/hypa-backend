package com.hypa.agent.entity

import jakarta.persistence.*
import java.time.LocalDateTime
import java.time.LocalTime

@Entity
@Table(
    name = "agent_availability",
    uniqueConstraints = [
        UniqueConstraint(
            name = "uk_agent_availability_application",
            columnNames = ["application_id"]
        )
    ]
)
class AgentAvailabilityEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    // =========================================================
    // APPLICATION
    // =========================================================

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "application_id",
        nullable = false,
        unique = true
    )
    var application: AgentApplicationEntity,

    // =========================================================
    // AVAILABILITY
    // =========================================================

    @Column(
        name = "is_available",
        nullable = false
    )
    var isAvailable: Boolean = true,

    @Column(name = "available_from")
    var availableFrom: LocalTime? = null,

    @Column(name = "available_to")
    var availableTo: LocalTime? = null,

    @Column(
        name = "available_days",
        length = 1000
    )
    var availableDays: String? = null,

    // =========================================================
    // AUDIT
    // =========================================================

    @Column(
        name = "created_at",
        nullable = false
    )
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(
        name = "updated_at",
        nullable = false
    )
    var updatedAt: LocalDateTime = LocalDateTime.now()
)