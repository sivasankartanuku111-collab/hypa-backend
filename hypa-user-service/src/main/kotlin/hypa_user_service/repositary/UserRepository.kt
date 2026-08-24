package hypa_user_service.repositary


import hypa_user_service.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface UserRepository : JpaRepository<UserEntity, Long> {

    fun findByMobileNumber(
        mobileNumber: String
    ): Optional<UserEntity>

    fun findByEmail(
        email: String
    ): Optional<UserEntity>

    fun existsByMobileNumber(
        mobileNumber: String
    ): Boolean

    fun existsByEmail(
        email: String
    ): Boolean
}