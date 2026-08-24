package com.hypa.backend.auth.entity


import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "otp")
class Otp(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val mobileNumber: String,

    @Column(nullable = false)
    val otp: String,

    @Column(nullable = false)
    val expiresAt: LocalDateTime,

    @Column(nullable = false)
    var verified: Boolean = false,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
)