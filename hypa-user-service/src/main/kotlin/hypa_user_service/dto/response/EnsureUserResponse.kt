package hypa_user_service.dto.response

data class EnsureUserResponse(
    val user: UserResponse,
    val isNewUser: Boolean
)