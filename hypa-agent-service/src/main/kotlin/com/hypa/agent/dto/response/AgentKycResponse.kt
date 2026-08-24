package com.hypa.agent.dto.response

import com.hypa.agent.entity.KycVerificationStatus
import java.time.LocalDateTime

data class AgentKycResponse(
    val id: Long,
    val applicationId: Long,
    val documentType: String,
    val documentNumber: String,
    val documentFrontUrl: String?,
    val documentBackUrl: String?,
    val selfieUrl: String?,
    val verificationStatus: KycVerificationStatus,
    val rejectionReason: String?
)