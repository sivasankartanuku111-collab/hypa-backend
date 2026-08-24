package com.hypa.backend.auth.repositary

import com.hypa.backend.auth.entity.Otp
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface OtpRepository : JpaRepository<Otp, Long> {

    fun findTopByMobileNumberOrderByCreatedAtDesc(
        mobileNumber: String
    ): Optional<Otp>
}