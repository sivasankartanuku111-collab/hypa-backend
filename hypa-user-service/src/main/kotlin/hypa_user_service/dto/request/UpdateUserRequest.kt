package hypa_user_service.dto.request

import jakarta.validation.constraints.Email

import jakarta.validation.constraints.NotBlank

data class UpdateUserRequest(

    @field:NotBlank
    val fullName: String,

    @field:Email
    val email: String?,

    @field:NotBlank
    val gender: String
)