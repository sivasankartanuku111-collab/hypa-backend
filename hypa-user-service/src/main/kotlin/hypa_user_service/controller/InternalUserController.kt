package hypa_user_service.controller

import hypa_user_service.dto.request.EnsureUserRequest
import hypa_user_service.dto.response.EnsureUserResponse
import hypa_user_service.dto.response.UserResponse
import hypa_user_service.service.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/internal/users")
class InternalUserController(
    private val userService: UserService
) {

    @PostMapping("/ensure")
    fun ensureUser(
        @RequestBody request: EnsureUserRequest
    ): EnsureUserResponse {

        val result = userService.ensureUser(request)

        return EnsureUserResponse(
            user = result.user,
            isNewUser = result.isNewUser
        )
    }

    @GetMapping("/test")
    fun test(): String {
        return "User service working"
    }
}