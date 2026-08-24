package com.hypa.agent.service

import com.hypa.agent.dto.request.address.CreateAddressRequest
import com.hypa.agent.dto.request.address.UpdateAddressRequest
import com.hypa.agent.dto.response.AddressResponse
import com.hypa.agent.entity.address.AddressEntity
import com.hypa.agent.repository.address.AddressRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class AddressService(
    private val addressRepository: AddressRepository
) {

    @Transactional
    fun createAddress(
        userId: Long,
        request: CreateAddressRequest
    ): AddressResponse {

        if (request.isDefault) {
            removeExistingDefault(userId)
        }

        val address = AddressEntity(
            userId = userId,
            addressType = request.addressType,
            fullName = request.fullName,
            mobileNumber = request.mobileNumber,
            addressLine1 = request.addressLine1,
            addressLine2 = request.addressLine2,
            city = request.city,
            state = request.state,
            pincode = request.pincode,
            latitude = request.latitude,
            longitude = request.longitude,
            isDefault = request.isDefault
        )

        val saved = addressRepository.save(address)

        return toResponse(saved)
    }

    @Transactional(readOnly = true)
    fun getAddresses(
        userId: Long
    ): List<AddressResponse> {

        return addressRepository
            .findByUserIdOrderByIsDefaultDescCreatedAtDesc(userId)
            .map(::toResponse)
    }

    @Transactional(readOnly = true)
    fun getAddress(
        userId: Long,
        addressId: Long
    ): AddressResponse {

        val address = addressRepository
            .findByIdAndUserId(addressId, userId)
            ?: throw IllegalArgumentException(
                "Address not found"
            )

        return toResponse(address)
    }

    @Transactional
    fun updateAddress(
        userId: Long,
        addressId: Long,
        request: UpdateAddressRequest
    ): AddressResponse {

        val address = addressRepository
            .findByIdAndUserId(addressId, userId)
            ?: throw IllegalArgumentException(
                "Address not found"
            )

        if (request.isDefault) {
            removeExistingDefault(userId)
        }

        address.addressType = request.addressType
        address.fullName = request.fullName
        address.mobileNumber = request.mobileNumber
        address.addressLine1 = request.addressLine1
        address.addressLine2 = request.addressLine2
        address.city = request.city
        address.state = request.state
        address.pincode = request.pincode
        address.latitude = request.latitude
        address.longitude = request.longitude
        address.isDefault = request.isDefault
        address.updatedAt = LocalDateTime.now()

        return toResponse(
            addressRepository.save(address)
        )
    }

    @Transactional
    fun deleteAddress(
        userId: Long,
        addressId: Long
    ) {

        val address = addressRepository
            .findByIdAndUserId(addressId, userId)
            ?: throw IllegalArgumentException(
                "Address not found"
            )

        addressRepository.delete(address)
    }

    @Transactional
    fun setDefaultAddress(
        userId: Long,
        addressId: Long
    ): AddressResponse {

        val address = addressRepository
            .findByIdAndUserId(addressId, userId)
            ?: throw IllegalArgumentException(
                "Address not found"
            )

        removeExistingDefault(userId)

        address.isDefault = true
        address.updatedAt = LocalDateTime.now()

        return toResponse(
            addressRepository.save(address)
        )
    }

    private fun removeExistingDefault(
        userId: Long
    ) {

        val currentDefault =
            addressRepository.findByUserIdAndIsDefaultTrue(userId)

        currentDefault?.let {
            it.isDefault = false
            it.updatedAt = LocalDateTime.now()
            addressRepository.save(it)
        }
    }

    private fun toResponse(
        address: AddressEntity
    ): AddressResponse {

        return AddressResponse(
            id = address.id!!,
            userId = address.userId,
            addressType = address.addressType,
            fullName = address.fullName,
            mobileNumber = address.mobileNumber,
            addressLine1 = address.addressLine1,
            addressLine2 = address.addressLine2,
            city = address.city,
            state = address.state,
            pincode = address.pincode,
            latitude = address.latitude,
            longitude = address.longitude,
            isDefault = address.isDefault,
            createdAt = address.createdAt,
            updatedAt = address.updatedAt
        )
    }
}