package com.hypa.agent.controller.order


import com.hypa.agent.dto.request.order.CreateOrderRequest
import com.hypa.agent.dto.response.order.OrderResponse
import com.hypa.agent.service.order.OrderService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/orders")
class OrderController(

    private val orderService: OrderService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createOrder(

        @RequestHeader("X-User-Id")
        userId: Long,

        @Valid
        @RequestBody
        request: CreateOrderRequest

    ): OrderResponse {

        return orderService.createOrder(
            userId = userId,
            request = request
        )
    }


    @GetMapping
    fun getOrders(

        @RequestHeader("X-User-Id")
        userId: Long

    ): List<OrderResponse> {

        return orderService.getOrders(
            userId
        )
    }


    @GetMapping("/{orderId}")
    fun getOrder(

        @RequestHeader("X-User-Id")
        userId: Long,

        @PathVariable
        orderId: Long

    ): OrderResponse {

        return orderService.getOrder(
            userId = userId,
            orderId = orderId
        )
    }


    @PutMapping("/{orderId}/cancel")
    fun cancelOrder(

        @RequestHeader("X-User-Id")
        userId: Long,

        @PathVariable
        orderId: Long

    ): OrderResponse {

        return orderService.cancelOrder(
            userId = userId,
            orderId = orderId
        )
    }
}