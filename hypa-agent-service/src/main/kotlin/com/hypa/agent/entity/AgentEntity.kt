package com.hypa.agent.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime


@Entity
@Table(
    name = "agents",
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["user_id"])
    ]
)
class AgentEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "user_id", nullable = false, unique = true)
    var userId: Long,

    // Personal Information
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
    var profileImage: String? = null,

    // Experience
    @Column
    var experienceYears: Int? = null,

    // Verification
    @Column(nullable = false)
    var isVerified: Boolean = false,

    @Column(nullable = false)
    var isActive: Boolean = false,

    @Column(nullable = false)
    var isOnboardingCompleted: Boolean = false,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var onboardingStatus: OnboardingStatus =
        OnboardingStatus.DRAFT,

    @Column(nullable = false, updatable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
)