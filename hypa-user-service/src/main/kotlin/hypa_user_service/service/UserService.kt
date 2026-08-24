package hypa_user_service.service

import hypa_user_service.dto.request.EnsureUserRequest
import hypa_user_service.dto.request.RegisterUserRequest
import hypa_user_service.dto.request.UpdateUserRequest
import hypa_user_service.dto.response.EnsureUserResponse
import hypa_user_service.dto.response.UserResponse
import hypa_user_service.entity.UserEntity
import hypa_user_service.entity.UserMode
import hypa_user_service.entity.UserRole
import hypa_user_service.repositary.UserRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime


@Service
class UserService(
    private val userRepository: UserRepository
) {

    // =====================================================
    // ENSURE USER
    // Called by AUTH-SERVICE after OTP verification
    // =====================================================

    fun ensureUser(
        request: EnsureUserRequest
    ): EnsureUserResponse {

        val existingUser =
            userRepository.findByMobileNumber(
                request.mobileNumber
            )

        val user: UserEntity
        val isNewUser: Boolean

        if (existingUser.isPresent) {

            user = existingUser.get()
            isNewUser = false

        } else {

            user = userRepository.save(
                UserEntity(
                    fullName = "HYPa User",
                    mobileNumber = request.mobileNumber,
                    email = null,
                    gender = null,
                    profileImageUrl = null,
                    role = UserRole.CUSTOMER,
                    activeMode = UserMode.CUSTOMER,
                    isVerified = true,
                    isActive = true
                )
            )

            isNewUser = true
        }

        return EnsureUserResponse(
            user = toUserResponse(user),
            isNewUser = isNewUser
        )
    }


    // =====================================================
    // GET CURRENT USER
    // GET /api/v1/users/me
    // =====================================================

    fun getCurrentUser(
        mobileNumber: String
    ): UserResponse {

        val user =
            userRepository
                .findByMobileNumber(mobileNumber)
                .orElseThrow {
                    RuntimeException(
                        "User not found with mobile number: $mobileNumber"
                    )
                }

        return toUserResponse(user)
    }


    // =====================================================
    // REGISTER USER
    // POST /api/v1/users/register
    // =====================================================

    fun register(
        request: RegisterUserRequest
    ): UserEntity {

        val existingUser =
            userRepository.findByMobileNumber(
                request.mobileNumber
            )

        if (existingUser.isPresent) {
            throw RuntimeException(
                "User already exists with mobile number: " +
                        request.mobileNumber
            )
        }

        val user = UserEntity(
            fullName = request.fullName,
            mobileNumber = request.mobileNumber,
            email = request.email,
            gender = null,
            profileImageUrl = null,
            role = UserRole.CUSTOMER,
            activeMode = UserMode.CUSTOMER,
            isVerified = false,
            isActive = true
        )

        return userRepository.save(user)
    }


    // =====================================================
    // GET USER BY ID
    // =====================================================

    fun getUser(
        id: Long
    ): UserEntity {

        return userRepository
            .findById(id)
            .orElseThrow {
                RuntimeException(
                    "User not found with id: $id"
                )
            }
    }


    // =====================================================
    // GET ALL USERS
    // =====================================================

    fun getAllUsers(): List<UserEntity> {

        return userRepository.findAll()
    }


    // =====================================================
    // UPDATE USER BY ID
    // PUT /api/v1/users/{id}
    // =====================================================

    fun updateUser(
        id: Long,
        request: UpdateUserRequest
    ): UserEntity {

        val user =
            userRepository
                .findById(id)
                .orElseThrow {
                    RuntimeException(
                        "User not found with id: $id"
                    )
                }

        user.fullName = request.fullName
        user.email = request.email
        user.gender = request.gender

        user.updatedAt =
            LocalDateTime.now()

        return userRepository.save(user)
    }


    // =====================================================
    // UPDATE CURRENT LOGGED-IN USER
    // PUT /api/v1/users/me
    // =====================================================

    fun updateCurrentUser(
        mobileNumber: String,
        request: UpdateUserRequest
    ): UserResponse {

        val user =
            userRepository
                .findByMobileNumber(mobileNumber)
                .orElseThrow {
                    RuntimeException(
                        "User not found with mobile number: $mobileNumber"
                    )
                }

        user.fullName =
            request.fullName

        user.email =
            request.email

        user.gender =
            request.gender

        user.updatedAt =
            LocalDateTime.now()

        val updatedUser =
            userRepository.save(user)

        return toUserResponse(updatedUser)
    }


    // =====================================================
    // SWITCH CUSTOMER / AGENT MODE
    // =====================================================

    fun switchMode(
        mobileNumber: String,
        requestedMode: String
    ): UserResponse {

        val user =
            userRepository
                .findByMobileNumber(mobileNumber)
                .orElseThrow {
                    RuntimeException(
                        "User not found with mobile number: $mobileNumber"
                    )
                }

        val newMode =
            try {

                UserMode.valueOf(
                    requestedMode.uppercase()
                )

            } catch (e: IllegalArgumentException) {

                throw RuntimeException(
                    "Invalid mode. Allowed values: CUSTOMER, AGENT"
                )
            }

        user.activeMode =
            newMode

        user.updatedAt =
            LocalDateTime.now()

        val updatedUser =
            userRepository.save(user)

        return toUserResponse(updatedUser)
    }


    // =====================================================
    // COMMON USER RESPONSE MAPPER
    // =====================================================

    private fun toUserResponse(
        user: UserEntity
    ): UserResponse {

        return UserResponse(

            id = user.id!!,

            fullName =
                user.fullName,

            mobileNumber =
                user.mobileNumber,

            email =
                user.email,

            gender =
                user.gender,

            profileImageUrl =
                user.profileImageUrl,

            role =
                user.role.name,

            activeMode =
                user.activeMode.name,

            isVerified =
                user.isVerified,

            isActive =
                user.isActive
        )
    }
}