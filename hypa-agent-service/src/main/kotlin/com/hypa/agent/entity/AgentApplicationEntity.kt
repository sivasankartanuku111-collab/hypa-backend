package com.hypa.agent.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(
    name = "agent_applications",
    indexes = [
        Index(
            name = "idx_agent_application_user",
            columnList = "user_id"
        ),
        Index(
            name = "idx_agent_application_status",
            columnList = "status"
        )
    ]
)
class AgentApplicationEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    /**
     * User from User Service.
     *
     * No AgentEntity exists at this stage.
     */
    @Column(name = "user_id", nullable = false)
    var userId: Long,

    // =========================================================
    // PERSONAL INFORMATION
    // =========================================================

    @Column(nullable = false)
    var fullName: String,

    @Column(nullable = false)
    var mobileNumber: String,

    @Column
    var email: String? = null,

    @Column
    var gender: String? = null,

    @Column
    var dateOfBirth: LocalDate? = null,

    @Column(length = 1000)
    var address: String? = null,

    @Column
    var city: String? = null,

    @Column
    var state: String? = null,

    @Column
    var pincode: String? = null,

    @Column(length = 2000)
    var bio: String? = null,

    @Column
    var experienceYears: Int? = null,

    // =========================================================
    // APPLICATION STATUS
    // =========================================================

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    var status: AgentApplicationStatus =
        AgentApplicationStatus.DRAFT,

    // =========================================================
    // APPROVED AGENT
    // =========================================================

    /**
     * This remains null until admin approves
     * the application and AgentEntity is created.
     */
    @Column(name = "agent_id")
    var agentId: Long? = null,

    // =========================================================
    // ADMIN REVIEW
    // =========================================================

    @Column(length = 1000)
    var rejectionReason: String? = null,

    @Column(nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
)