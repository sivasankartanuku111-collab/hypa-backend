package com.hypa.backend.auth.controller

import com.hypa.backend.auth.dto.LoginResponse
import com.hypa.backend.auth.dto.SendOtpRequest
import com.hypa.backend.auth.dto.SendOtpResponse
import com.hypa.backend.auth.dto.VerifyOtpRequest
import com.hypa.backend.auth.dto.VerifyOtpResponse
import com.hypa.backend.auth.jwt.JwtService
import com.hypa.backend.auth.service.OtpService
import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val jwtService: JwtService,
    private val otpService: OtpService
) {

    private val logger =
        LoggerFactory.getLogger(AuthController::class.java)

    @GetMapping("/token")
    fun generateToken(): Map<String, String> {

        logger.info("Generate token API called")

        val token = jwtService.generateAccessToken(
            userId = 1L,
            mobile = "9876543210",
            role = "CUSTOMER"
        )

        logger.info("Access token generated successfully")

        return mapOf("token" to token)
    }

    @PostMapping("/send-otp")
    fun sendOtp(
        @Valid
        @RequestBody request: SendOtpRequest
    ): SendOtpResponse {

        logger.info(
            "Send OTP API called for mobile: {}",
            request.mobileNumber
        )

        val response =
            otpService.sendOtp(request.mobileNumber)

        logger.info(
            "OTP request processed successfully for mobile: {}",
            request.mobileNumber
        )

        return response
    }

    @PostMapping("/verify-otp")
    fun verifyOtp(
        @Valid
        @RequestBody request: VerifyOtpRequest
    ): VerifyOtpResponse {

        logger.info(
            "Verify OTP API called for mobile: {}",
            request.mobileNumber
        )

        val response =
            otpService.verifyOtp(request)

        logger.info(
            "OTP verification completed for mobile: {}",
            request.mobileNumber
        )

        return response
    }
}