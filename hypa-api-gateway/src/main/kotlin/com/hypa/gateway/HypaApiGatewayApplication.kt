package com.hypa.gateway

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@SpringBootApplication
@EnableFeignClients

class HypaApiGatewayApplication

fun main(args: Array<String>) {
	runApplication<HypaApiGatewayApplication>(*args)
}
