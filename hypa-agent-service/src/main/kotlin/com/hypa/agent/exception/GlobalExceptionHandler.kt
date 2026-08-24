package com.hypa.agent.exception

import com.hypa.agent.dto.response.ApiErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    // ==========================================
    // Runtime exceptions
    // ==========================================

    @ExceptionHandler(RuntimeException::class)
    fun handleRuntimeException(
        ex: RuntimeException
    ): ResponseEntity<ApiErrorResponse> {

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(
                ApiErrorResponse(
                    message = ex.message ?: "Something went wrong"
                )
            )
    }

    // ==========================================
    // Validation exceptions
    // ==========================================

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(
        ex: MethodArgumentNotValidException
    ): ResponseEntity<ApiErrorResponse> {

        val errors = ex.bindingResult
            .fieldErrors
            .associate {
                it.field to (it.defaultMessage ?: "Invalid value")
            }

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(
                ApiErrorResponse(
                    message = "Validation failed",
                    errors = errors
                )
            )
    }

    // ==========================================
    // Generic exception
    // ==========================================

    @ExceptionHandler(Exception::class)
    fun handleGenericException(
        ex: Exception
    ): ResponseEntity<ApiErrorResponse> {

        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(
                ApiErrorResponse(
                    message = "Internal server error"
                )
            )
    }
}