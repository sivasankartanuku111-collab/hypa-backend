package com.hypa.agent.entity.address

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(
    name = "addresses",
    indexes = [
        Index(name = "idx_address_user_id", columnList = "user_id")
    ]
)
class AddressEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "user_id", nullable = false)
    var userId: Long,

    @Column(name = "address_type", nullable = false)
    var addressType: String,

    @Column(name = "full_name", nullable = false)
    var fullName: String,

    @Column(name = "mobile_number", nullable = false)
    var mobileNumber: String,

    @Column(name = "address_line1", nullable = false, length = 500)
    var addressLine1: String,

    @Column(name = "address_line2", length = 500)
    var addressLine2: String? = null,

    @Column(nullable = false)
    var city: String,

    @Column(nullable = false)
    var state: String,

    @Column(nullable = false)
    var pincode: String,

    @Column
    var latitude: Double? = null,

    @Column
    var longitude: Double? = null,

    @Column(name = "is_default", nullable = false)
    var isDefault: Boolean = false,

    @Column(nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
)