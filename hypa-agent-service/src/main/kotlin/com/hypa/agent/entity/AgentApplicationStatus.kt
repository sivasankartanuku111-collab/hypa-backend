package com.hypa.agent.entity

enum class AgentApplicationStatus {

    /**
     * User has started onboarding.
     */
    DRAFT,

    /**
     * User has completed onboarding
     * and submitted the application.
     */
    SUBMITTED,

    /**
     * Admin is reviewing the application.
     */
    UNDER_REVIEW,

    /**
     * Admin approved the application.
     */
    APPROVED,

    /**
     * Admin rejected the application.
     */
    REJECTED
}