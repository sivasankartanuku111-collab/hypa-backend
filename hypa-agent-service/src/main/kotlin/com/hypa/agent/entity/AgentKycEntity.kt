package com.hypa.agent.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import java.time.LocalDateTime

import jakarta.persistence.*

@Entity
@Table(
    name = "agent_kyc",
    uniqueConstraints = [
        UniqueConstraint(
            name = "uk_agent_kyc_application",
            columnNames = ["application_id"]
        )
    ],
    indexes = [
        Index(
            name = "idx_agent_kyc_application",
            columnList = "application_id"
        ),
        Index(
            name = "idx_agent_kyc_verification_status",
            columnList = "verification_status"
        )
    ]
)
class AgentKycEntity(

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
    // KYC INFORMATION
    // =========================================================

    @Column(
        name = "document_type",
        nullable = false,
        length = 50
    )
    var documentType: String,

    @Column(
        name = "document_number",
        nullable = false,
        length = 100
    )
    var documentNumber: String,

    // =========================================================
    // DOCUMENTS
    // =========================================================

    @Column(
        name = "document_front_url",
        length = 500
    )
    var documentFrontUrl: String? = null,

    @Column(
        name = "document_back_url",
        length = 500
    )
    var documentBackUrl: String? = null,

    @Column(
        name = "selfie_url",
        length = 500
    )
    var selfieUrl: String? = null,

    // =========================================================
    // VERIFICATION
    // =========================================================

    @Enumerated(EnumType.STRING)
    @Column(
        name = "verification_status",
        nullable = false
    )
    var verificationStatus: KycVerificationStatus =
        KycVerificationStatus.PENDING,

    @Column(
        name = "rejection_reason",
        length = 500
    )
    var rejectionReason: String? = null,

    @Column(name = "verified_at")
    var verifiedAt: LocalDateTime? = null,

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