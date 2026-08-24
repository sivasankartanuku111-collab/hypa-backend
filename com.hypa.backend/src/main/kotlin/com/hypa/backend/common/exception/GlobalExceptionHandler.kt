package com.hypa.backend.common.exception

import com.hypa.backend.common.response.ErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException::class)
    fun handleUserNotFound(
        ex: UserNotFoundException
    ): ResponseEntity<ErrorResponse> {

        return ResponseEntity(
            ErrorResponse(
                message = ex.message ?: "User not found"
            ),
            HttpStatus.NOT_FOUND
        )
    }

    @ExceptionHandler(UserAlreadyExistsException::class)
    fun handleUserAlreadyExists(
        ex: UserAlreadyExistsException
    ): ResponseEntity<ErrorResponse> {

        return ResponseEntity(
            ErrorResponse(
                message = ex.message ?: "User already exists"
            ),
            HttpStatus.CONFLICT
        )
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun validationException(
        ex: MethodArgumentNotValidException
    ): ResponseEntity<ErrorResponse> {

        val errors = ex.bindingResult
            .fieldErrors
            .map { "${it.field}: ${it.defaultMessage}" }

        return ResponseEntity(
            ErrorResponse(
                message = "Validation Failed",
                errors = errors
            ),
            HttpStatus.BAD_REQUEST
        )
    }

    @ExceptionHandler(Exception::class)
    fun handleException(
        ex: Exception
    ): ResponseEntity<ErrorResponse> {

        return ResponseEntity(
            ErrorResponse(
                message = ex.message ?: "Internal Server Error"
            ),
            HttpStatus.INTERNAL_SERVER_ERROR
        )
    }
}