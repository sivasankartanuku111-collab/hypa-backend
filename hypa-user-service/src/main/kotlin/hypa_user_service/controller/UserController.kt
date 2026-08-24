package hypa_user_service.controller

import hypa_user_service.dto.request.RegisterUserRequest
import hypa_user_service.dto.request.SwitchModeRequest
import hypa_user_service.dto.request.UpdateUserRequest
import hypa_user_service.dto.response.ApiResponse
import hypa_user_service.dto.response.RegisterUserResponse
import hypa_user_service.dto.response.UserResponse
import hypa_user_service.service.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val userService: UserService
) {

    // =====================================================
    // GET CURRENT LOGGED-IN USER
    // GET /api/v1/users/me
    // =====================================================

    @GetMapping("/me")
    fun me(): UserResponse {

        val authentication = SecurityContextHolder
            .getContext()
            .authentication

        if (
            authentication == null ||
            !authentication.isAuthenticated ||
            authentication.name == "anonymousUser"
        ) {
            throw RuntimeException("User not authenticated")
        }

        return userService.getCurrentUser(
            authentication.name
        )
    }


    // =====================================================
    // UPDATE CURRENT LOGGED-IN USER
    // PUT /api/v1/users/me
    // =====================================================

    @PutMapping("/me")
    fun updateMe(
        @Valid @RequestBody request: UpdateUserRequest
    ): UserResponse {

        val authentication = SecurityContextHolder
            .getContext()
            .authentication

        if (
            authentication == null ||
            !authentication.isAuthenticated ||
            authentication.name == "anonymousUser"
        ) {
            throw RuntimeException("User not authenticated")
        }

        return userService.updateCurrentUser(
            authentication.name,
            request
        )
    }


    // =====================================================
    // REGISTER USER
    // POST /api/v1/users/register
    // =====================================================

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun register(
        @Valid @RequestBody request: RegisterUserRequest
    ): ApiResponse<RegisterUserResponse> {

        val user = userService.register(request)

        return ApiResponse(
            success = true,
            message = "User registered successfully",
            data = RegisterUserResponse(
                id = user.id!!
            )
        )
    }


    // =====================================================
    // GET USER BY ID
    // GET /api/v1/users/{id}
    // =====================================================

    @GetMapping("/{id}")
    fun getUser(
        @PathVariable id: Long
    ): UserResponse {

        val user = userService.getUser(id)

        return UserResponse(
            id = user.id!!,
            fullName = user.fullName,
            mobileNumber = user.mobileNumber,
            email = user.email,
            gender = user.gender,
            profileImageUrl = user.profileImageUrl,
            role = user.role.name,
            activeMode = user.activeMode.name,
            isVerified = user.isVerified,
            isActive = user.isActive
        )
    }


    // =====================================================
    // GET ALL USERS
    // GET /api/v1/users
    // =====================================================

    @GetMapping
    fun getAllUsers(): List<UserResponse> {

        return userService
            .getAllUsers()
            .map { user ->

                UserResponse(
                    id = user.id!!,
                    fullName = user.fullName,
                    mobileNumber = user.mobileNumber,
                    email = user.email,
                    gender = user.gender,
                    profileImageUrl = user.profileImageUrl,
                    role = user.role.name,
                    activeMode = user.activeMode.name,
                    isVerified = user.isVerified,
                    isActive = user.isActive
                )
            }
    }


    // =====================================================
    // TEMPORARY TEST API
    // GET /api/v1/users/test
    // =====================================================

    @GetMapping("/test")
    fun test(): String {

        return "USER SERVICE IS WORKING"
    }

    // =====================================================
// SWITCH CUSTOMER / AGENT MODE
// =====================================================

    @PutMapping("/me/mode")
    fun switchMode(
        @Valid @RequestBody request: SwitchModeRequest
    ): UserResponse {

        val authentication = SecurityContextHolder
            .getContext()
            .authentication

        if (
            authentication == null ||
            !authentication.isAuthenticated ||
            authentication.name == "anonymousUser"
        ) {
            throw RuntimeException("User not authenticated")
        }

        return userService.switchMode(
            mobileNumber = authentication.name,
            requestedMode = request.mode
        )
    }
}