package hypa_user_service.entity



import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
class UserEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var fullName: String,

    @Column(nullable = false, unique = true)
    var mobileNumber: String,

    @Column(unique = true)
    var email: String? = null,

    @Column
    var gender: String? = null,

    @Column(
        name = "profile_image_url",
        length = 500
    )
    var profileImageUrl: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var role: UserRole = UserRole.CUSTOMER,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var activeMode: UserMode = UserMode.CUSTOMER,

    @Column(nullable = false)
    var isVerified: Boolean = false,

    @Column(nullable = false)
    var isActive: Boolean = true,

    @Column(nullable = false, updatable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
)