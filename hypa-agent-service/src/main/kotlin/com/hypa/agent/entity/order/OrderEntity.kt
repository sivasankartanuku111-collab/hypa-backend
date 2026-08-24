package com.hypa.agent.entity.order


import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

@Entity
@Table(
    name = "orders",
    indexes = [
        Index(name = "idx_order_user_id", columnList = "user_id"),
        Index(name = "idx_order_status", columnList = "status"),
        Index(name = "idx_order_service_id", columnList = "service_id")
    ]
)
class OrderEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "user_id", nullable = false)
    var userId: Long,

    @Column(name = "service_id", nullable = false)
    var serviceId: Long,

    @Column(name = "address_id", nullable = false)
    var addressId: Long,

    @Column(length = 2000)
    var description: String? = null,

    @Column(name = "scheduled_date")
    var scheduledDate: LocalDate? = null,

    @Column(name = "scheduled_time")
    var scheduledTime: LocalTime? = null,

    @Column(name = "estimated_amount")
    var estimatedAmount: Double? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: OrderStatus = OrderStatus.PENDING,

    @Column(nullable = false, updatable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
)