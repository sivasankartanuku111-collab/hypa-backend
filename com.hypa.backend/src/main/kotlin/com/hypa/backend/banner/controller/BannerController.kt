package com.hypa.backend.banner.controller

import com.hypa.backend.banner.dto.CreateBannerRequest
import com.hypa.backend.banner.service.BannerService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/banner")
class BannerController(
    private val bannerService: BannerService
) {

    @PostMapping
    fun create(
        @RequestBody request: CreateBannerRequest
    ) =
        bannerService.create(request)

    @GetMapping
    fun getAll() =
        bannerService.getAll()

    @DeleteMapping("/{id}")
    fun delete(
        @PathVariable id: Long
    ) {
        bannerService.delete(id)
    }
}