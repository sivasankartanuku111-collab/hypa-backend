package com.hypa.agent.controller


import com.hypa.agent.dto.request.address.CreateAddressRequest
import com.hypa.agent.dto.request.address.UpdateAddressRequest
import com.hypa.agent.dto.response.AddressResponse
import com.hypa.agent.service.AddressService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/addresses")
class AddressController(
    private val addressService: AddressService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createAddress(
        @RequestHeader("X-User-Id")
        userId: Long,

        @Valid
        @RequestBody
        request: CreateAddressRequest
    ): AddressResponse {

        return addressService.createAddress(
            userId = userId,
            request = request
        )
    }

    @GetMapping
    fun getAddresses(
        @RequestHeader("X-User-Id")
        userId: Long
    ): List<AddressResponse> {

        return addressService.getAddresses(userId)
    }

    @GetMapping("/{addressId}")
    fun getAddress(
        @RequestHeader("X-User-Id")
        userId: Long,

        @PathVariable
        addressId: Long
    ): AddressResponse {

        return addressService.getAddress(
            userId = userId,
            addressId = addressId
        )
    }

    @PutMapping("/{addressId}")
    fun updateAddress(
        @RequestHeader("X-User-Id")
        userId: Long,

        @PathVariable
        addressId: Long,

        @Valid
        @RequestBody
        request: UpdateAddressRequest
    ): AddressResponse {

        return addressService.updateAddress(
            userId = userId,
            addressId = addressId,
            request = request
        )
    }

    @DeleteMapping("/{addressId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteAddress(
        @RequestHeader("X-User-Id")
        userId: Long,

        @PathVariable
        addressId: Long
    ) {

        addressService.deleteAddress(
            userId = userId,
            addressId = addressId
        )
    }

    @PutMapping("/{addressId}/default")
    fun setDefaultAddress(
        @RequestHeader("X-User-Id")
        userId: Long,

        @PathVariable
        addressId: Long
    ): AddressResponse {

        return addressService.setDefaultAddress(
            userId = userId,
            addressId = addressId
        )
    }
}