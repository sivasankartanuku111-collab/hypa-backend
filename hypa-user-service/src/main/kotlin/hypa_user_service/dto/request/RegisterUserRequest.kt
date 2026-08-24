package hypa_user_service.dto.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

data class RegisterUserRequest(

    @field:NotBlank(message = "Full name is required")
    val fullName: String,

    @field:Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Invalid mobile number"
    )
    val mobileNumber: String,

    @field:Email(message = "Invalid email")
    val email: String
)