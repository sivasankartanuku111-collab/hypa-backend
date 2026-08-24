package com.hypa.agent.entity


import jakarta.persistence.*
import java.time.LocalDateTime


@Entity
@Table(
    name = "agent_educations",
    indexes = [
        Index(
            name = "idx_agent_educations_application",
            columnList = "application_id"
        )
    ]
)
class AgentEducationEntity(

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
    // EDUCATION
    // =========================================================

    @Column(
        nullable = false,
        length = 150
    )
    var qualification: String,

    @Column(
        name = "institution_name",
        nullable = false,
        length = 200
    )
    var institutionName: String,

    @Column(
        name = "field_of_study",
        length = 150
    )
    var fieldOfStudy: String? = null,

    @Column(name = "start_year")
    var startYear: Int? = null,

    @Column(name = "end_year")
    var endYear: Int? = null,

    @Column(length = 500)
    var description: String? = null,

    @Column(
        name = "certificate_url",
        length = 500
    )
    var certificateUrl: String? = null,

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