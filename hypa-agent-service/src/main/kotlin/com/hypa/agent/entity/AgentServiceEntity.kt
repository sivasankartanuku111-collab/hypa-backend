package com.hypa.agent.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(
    name = "agent_services",

    uniqueConstraints = [
        UniqueConstraint(
            name = "uk_agent_service_sub_service",
            columnNames = [
                "agent_id",
                "service_id",
                "sub_service_id"
            ]
        )
    ],

    indexes = [
        Index(
            name = "idx_agent_services_agent",
            columnList = "agent_id"
        ),
        Index(
            name = "idx_agent_services_service",
            columnList = "service_id"
        ),
        Index(
            name = "idx_agent_services_sub_service",
            columnList = "sub_service_id"
        )
    ]
)
class AgentServiceEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "agent_id",
        nullable = false
    )
    var agent: AgentEntity,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "service_id",
        nullable = false
    )
    var service: ServiceEntity,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "sub_service_id",
        nullable = false
    )
    var subService: SubServiceEntity,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at", nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
)