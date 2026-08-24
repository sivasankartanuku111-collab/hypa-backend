package com.hypa.agent.service

import com.hypa.agent.dto.request.AgentServiceSelectionRequest
import com.hypa.agent.entity.AgentServiceEntity
import com.hypa.agent.repository.AgentRepository
import com.hypa.agent.repository.AgentServiceRepository
import com.hypa.agent.repository.ServiceRepository
import com.hypa.agent.repository.SubServiceRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AgentServiceService(
    private val agentRepository: AgentRepository,
    private val agentServiceRepository: AgentServiceRepository,
    private val serviceRepository: ServiceRepository,
    private val subServiceRepository: SubServiceRepository
) {

    @Transactional
    fun updateAgentServices(
        userId: Long,
        request: AgentServiceSelectionRequest
    ) {

        // 1. Find agent
        val agent = agentRepository
            .findByUserId(userId)
            .orElseThrow {
                RuntimeException(
                    "Agent not found for userId: $userId"
                )
            }

        // 2. Find service
        val service = serviceRepository
            .findById(request.serviceId)
            .orElseThrow {
                RuntimeException(
                    "Service not found: ${request.serviceId}"
                )
            }

        // 3. Find all selected sub-services
        val subServices =
            subServiceRepository.findAllById(
                request.subServiceIds
            )

        // Make sure all requested IDs actually exist
        if (subServices.size != request.subServiceIds.distinct().size) {
            throw RuntimeException(
                "One or more sub-services were not found"
            )
        }

        // 4. Validate that every sub-service belongs
        //    to the selected service
        subServices.forEach { subService ->

            if (subService.service.id != request.serviceId) {
                throw RuntimeException(
                    "Sub-service ${subService.id} does not belong " +
                            "to service ${request.serviceId}"
                )
            }
        }

        // 5. Remove existing selections for this agent
        agentServiceRepository.deleteByAgentId(
            agent.id!!
        )

        // 6. Create new selections
        val agentServices = subServices.map { subService ->

            AgentServiceEntity(
                agent = agent,
                service = service,
                subService = subService
            )
        }

        // 7. Save
        agentServiceRepository.saveAll(
            agentServices
        )
    }
}