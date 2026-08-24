package com.hypa.agent

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class HypaAgentServiceApplication

fun main(args: Array<String>) {
	runApplication<HypaAgentServiceApplication>(*args)
}
