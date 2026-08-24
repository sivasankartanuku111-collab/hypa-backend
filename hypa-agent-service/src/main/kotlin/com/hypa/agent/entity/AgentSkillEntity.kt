package com.hypa.agent.entity

import jakarta.persistence.*
import java.time.LocalDateTime


@Entity
@Table(
    name = "agent_skills",
    uniqueConstraints = [
        UniqueConstraint(
            name = "uk_application_skill_name",
            columnNames = [
                "application_id",
                "skill_name"
            ]
        )
    ],
    indexes = [
        Index(
            name = "idx_agent_skills_application",
            columnList = "application_id"
        )
    ]
)
class AgentSkillEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    // =========================================================
    // APPLICATION
    // =========================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "application_id",
        nullable = false
    )
    var application: AgentApplicationEntity,

    // =========================================================
    // SKILL
    // =========================================================

    @Column(
        name = "skill_name",
        nullable = false,
        length = 150
    )
    var skillName: String,

    @Column(
        name = "skill_level",
        nullable = false,
        length = 30
    )
    var skillLevel: String,

    @Column(name = "experience_years")
    var experienceYears: Int? = null,

    @Column(length = 500)
    var description: String? = null,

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