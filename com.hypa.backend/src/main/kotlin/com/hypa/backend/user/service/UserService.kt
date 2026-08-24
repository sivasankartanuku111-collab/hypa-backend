package com.hypa.backend.user.service


import com.hypa.backend.common.exception.UserAlreadyExistsException
import com.hypa.backend.common.exception.UserNotFoundException
import com.hypa.backend.user.dto.RegisterUserRequest
import com.hypa.backend.user.dto.UpdateUserRequest
import com.hypa.backend.user.dto.UserResponse
import com.hypa.backend.user.entity.User
import com.hypa.backend.user.entity.UserRole
import com.hypa.backend.user.repositary.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository
) {

    fun register(request: RegisterUserRequest): User {

        if (userRepository.existsByMobileNumber(request.mobileNumber))
            throw UserAlreadyExistsException("Mobile number already registered")

        if (userRepository.existsByEmail(request.email))
            throw UserAlreadyExistsException("Email already registered")

        val user = User(
            fullName = request.fullName,
            mobileNumber = request.mobileNumber,
            email = request.email,
            role = UserRole.CUSTOMER,
            isVerified = false,
            isActive = true
        )

        return userRepository.save(user)
    }

    fun getUser(id: Long): User {

        return userRepository.findById(id)
            .orElseThrow {
                UserNotFoundException("User not found")
            }
    }

    fun getAllUsers(): List<User> {
        return userRepository.findAll()
    }


    fun updateUser(id: Long, request: UpdateUserRequest): User {

        val user = userRepository.findById(id)
            .orElseThrow { RuntimeException("User not found") }

        user.fullName = request.fullname
        user.email = request.email

        return userRepository.save(user)
    }


    fun getCurrentUser(mobile: String?): UserResponse {

        val user = userRepository.findByMobileNumber(mobile)
            .orElseThrow { RuntimeException("User not found") }

        return UserResponse(
            id = user.id!!,
            fullName = user.fullName,
            mobileNumber = user.mobileNumber,
            email = user.email,
            role = user.role.name,
            isVerified = user.isVerified,
            isActive = user.isActive
        )
    }
}