package com.hypa.backend.auth.service

import com.hypa.backend.auth.dto.SendOtpResponse
import com.hypa.backend.auth.dto.UserResponse
import com.hypa.backend.auth.dto.VerifyOtpRequest
import com.hypa.backend.auth.dto.VerifyOtpResponse
import com.hypa.backend.auth.entity.Otp
import com.hypa.backend.auth.jwt.JwtProperties
import com.hypa.backend.auth.jwt.JwtService
import com.hypa.backend.auth.repositary.OtpRepository
import com.hypa.backend.user.client.EnsureUserRequest
import com.hypa.backend.user.client.UserServiceClient
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import kotlin.random.Random

@Service
class OtpService(
    private val otpRepository: OtpRepository,
    private val jwtProperties: JwtProperties,
    private val jwtService: JwtService,
    private val userServiceClient: UserServiceClient
) {

    fun sendOtp(
        mobileNumber: String
    ): SendOtpResponse {

        val otp = Random.nextInt(
            100000,
            999999
        ).toString()

        val otpEntity = Otp(
            mobileNumber = mobileNumber,
            otp = otp,
            expiresAt = LocalDateTime.now().plusMinutes(5)
        )

        otpRepository.save(otpEntity)

        return SendOtpResponse(
            mobileNumber = mobileNumber,
            otp = otp,
            expiresInSeconds = 300
        )
    }

    fun verifyOtp(
        request: VerifyOtpRequest
    ): VerifyOtpResponse {

        // 1. Find latest OTP
        val otpEntity = otpRepository
            .findTopByMobileNumberOrderByCreatedAtDesc(
                request.mobileNumber
            )
            .orElseThrow {
                RuntimeException("OTP not found")
            }

        // 2. Check OTP already used
        if (otpEntity.verified) {
            throw RuntimeException("OTP already used")
        }

        // 3. Check OTP value
        if (otpEntity.otp != request.otp) {
            throw RuntimeException("Invalid OTP")
        }

        // 4. Check OTP expiry
        if (otpEntity.expiresAt.isBefore(LocalDateTime.now())) {
            throw RuntimeException("OTP expired")
        }

        // 5. Mark OTP verified
        otpEntity.verified = true
        otpRepository.save(otpEntity)

        // 6. Call User Service
        val result = userServiceClient.ensureUser(
            EnsureUserRequest(
                mobileNumber = request.mobileNumber
            )
        )

        println("========== USER SERVICE RESPONSE ==========")
        println("User ID       = ${result.user.id}")
        println("User Name     = ${result.user.fullName}")
        println("Mobile        = ${result.user.mobileNumber}")
        println("Role          = ${result.user.role}")
        println("Is New User   = ${result.newUser}")
        println("Verified      = ${result.user.verified}")
        println("Active        = ${result.user.active}")
        println("============================================")

        val user = result.user

        // 7. Generate JWT
        val token = jwtService.generateAccessToken(
            userId = user.id,
            mobile = user.mobileNumber,
            role = user.role
        )

        // 8. Return login response
        return VerifyOtpResponse(
            success = true,
            message = "Login successful",

            isNewUser = result.newUser,

            accessToken = token,
            refreshToken = null,

            expiresIn = jwtProperties.expiration,

            user = UserResponse(
                id = user.id,
                fullName = user.fullName,
                mobileNumber = user.mobileNumber,
                email = user.email,
                role = user.role,
                isVerified = user.verified,
                isActive = user.active
            )
        )
    }
}