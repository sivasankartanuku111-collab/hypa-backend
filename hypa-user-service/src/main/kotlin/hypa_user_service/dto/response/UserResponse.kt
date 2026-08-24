package hypa_user_service.dto.response


data class UserResponse(

    val id: Long,

    val fullName: String,

    val mobileNumber: String,

    val email: String?,

    val gender: String?,

    val profileImageUrl: String?,

    val role: String,

    val activeMode: String,

    val isVerified: Boolean,

    val isActive: Boolean
)