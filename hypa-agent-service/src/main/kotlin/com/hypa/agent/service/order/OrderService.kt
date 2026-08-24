package com.hypa.agent.service.order

import com.hypa.agent.dto.request.order.CreateOrderRequest
import com.hypa.agent.dto.response.order.OrderResponse
import com.hypa.agent.entity.order.OrderEntity
import com.hypa.agent.entity.order.OrderStatus
import com.hypa.agent.repository.address.AddressRepository
import com.hypa.agent.repository.order.OrderRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class OrderService(

    private val orderRepository: OrderRepository,

    private val addressRepository: AddressRepository
) {

    @Transactional
    fun createOrder(
        userId: Long,
        request: CreateOrderRequest
    ): OrderResponse {

        // ==========================================
        // VERIFY ADDRESS BELONGS TO USER
        // ==========================================

        val address =
            addressRepository.findByIdAndUserId(
                request.addressId,
                userId
            )
                ?: throw IllegalArgumentException(
                    "Address not found"
                )


        // ==========================================
        // CREATE ORDER
        // ==========================================

        val order = OrderEntity(

            userId = userId,

            serviceId = request.serviceId,

            addressId = address.id!!,

            description = request.description,

            scheduledDate =
                request.scheduledDate,

            scheduledTime =
                request.scheduledTime,

            estimatedAmount =
                request.estimatedAmount,

            status =
                OrderStatus.PENDING
        )


        val savedOrder =
            orderRepository.save(order)


        return toResponse(savedOrder)
    }


    @Transactional(readOnly = true)
    fun getOrders(
        userId: Long
    ): List<OrderResponse> {

        return orderRepository
            .findByUserIdOrderByCreatedAtDesc(userId)
            .map(::toResponse)
    }


    @Transactional(readOnly = true)
    fun getOrder(
        userId: Long,
        orderId: Long
    ): OrderResponse {

        val order =
            orderRepository.findByIdAndUserId(
                orderId,
                userId
            )
                ?: throw IllegalArgumentException(
                    "Order not found"
                )

        return toResponse(order)
    }


    @Transactional
    fun cancelOrder(
        userId: Long,
        orderId: Long
    ): OrderResponse {

        val order =
            orderRepository.findByIdAndUserId(
                orderId,
                userId
            )
                ?: throw IllegalArgumentException(
                    "Order not found"
                )


        if (
            order.status == OrderStatus.COMPLETED
        ) {
            throw IllegalStateException(
                "Completed order cannot be cancelled"
            )
        }


        if (
            order.status == OrderStatus.CANCELLED
        ) {
            throw IllegalStateException(
                "Order is already cancelled"
            )
        }


        order.status =
            OrderStatus.CANCELLED

        order.updatedAt =
            LocalDateTime.now()


        return toResponse(
            orderRepository.save(order)
        )
    }


    private fun toResponse(
        order: OrderEntity
    ): OrderResponse {

        return OrderResponse(

            id = order.id!!,

            userId = order.userId,

            serviceId = order.serviceId,

            addressId = order.addressId,

            description = order.description,

            scheduledDate =
                order.scheduledDate,

            scheduledTime =
                order.scheduledTime,

            estimatedAmount =
                order.estimatedAmount,

            status =
                order.status,

            createdAt =
                order.createdAt,

            updatedAt =
                order.updatedAt
        )
    }
}