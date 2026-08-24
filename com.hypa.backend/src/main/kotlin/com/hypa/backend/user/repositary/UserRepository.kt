package com.hypa.backend.user.repositary

import com.hypa.backend.user.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface UserRepository : JpaRepository<User, Long> {

    fun findByMobileNumber(mobileNumber: String?): Optional<User>

    fun findByEmail(email: String): Optional<User>

    fun existsByMobileNumber(mobileNumber: String): Boolean

    fun existsByEmail(email: String): Boolean

    
}