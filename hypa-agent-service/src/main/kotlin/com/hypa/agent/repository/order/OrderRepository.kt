package com.hypa.agent.repository.order


import com.hypa.agent.entity.order.OrderEntity
import com.hypa.agent.entity.order.OrderStatus
import org.springframework.data.jpa.repository.JpaRepository

interface OrderRepository :
    JpaRepository<OrderEntity, Long> {

    fun findByUserIdOrderByCreatedAtDesc(
        userId: Long
    ): List<OrderEntity>

    fun findByIdAndUserId(
        id: Long,
        userId: Long
    ): OrderEntity?

    fun findByStatusOrderByCreatedAtDesc(
        status: OrderStatus
    ): List<OrderEntity>
}