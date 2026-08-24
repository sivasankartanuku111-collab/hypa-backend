package com.hypa.agent.repository.address

import com.hypa.agent.entity.address.AddressEntity
import org.springframework.data.jpa.repository.JpaRepository

interface AddressRepository :
    JpaRepository<AddressEntity, Long> {

    fun findByUserIdOrderByIsDefaultDescCreatedAtDesc(
        userId: Long
    ): List<AddressEntity>

    fun findByIdAndUserId(
        id: Long,
        userId: Long
    ): AddressEntity?

    fun findByUserIdAndIsDefaultTrue(
        userId: Long
    ): AddressEntity?

    fun existsByIdAndUserId(
        id: Long,
        userId: Long
    ): Boolean
}