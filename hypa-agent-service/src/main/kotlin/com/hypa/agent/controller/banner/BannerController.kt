package com.hypa.agent.controller.banner


import com.hypa.agent.dto.banner.BannerResponse
import com.hypa.agent.service.banner.BannerService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/banners")
class BannerController(
    private val bannerService: BannerService
) {

    @GetMapping
    fun getBanners(): List<BannerResponse> {
        return bannerService.getActiveBanners()
    }
}