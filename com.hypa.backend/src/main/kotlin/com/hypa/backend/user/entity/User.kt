package com.hypa.backend.user.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
class User(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    var fullName: String,

    val mobileNumber: String,

    @Column(nullable = true, unique = true)
    var email: String? = null,

    @Enumerated(EnumType.STRING)
    val role: UserRole,

    var isVerified: Boolean = false,

    var isActive: Boolean = true,

    val createdAt: LocalDateTime = LocalDateTime.now(),

    var updatedAt: LocalDateTime = LocalDateTime.now()
)