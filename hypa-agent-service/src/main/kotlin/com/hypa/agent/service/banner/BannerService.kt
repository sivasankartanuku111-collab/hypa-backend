package com.hypa.agent.service.banner


import com.hypa.agent.dto.banner.BannerResponse
import com.hypa.agent.repository.banner.BannerRepository
import org.springframework.stereotype.Service

@Service
class BannerService(
    private val bannerRepository: BannerRepository
) {

    fun getActiveBanners(): List<BannerResponse> {

        return bannerRepository
            .findByIsActiveTrueOrderByDisplayOrderAsc()
            .map { banner ->

                BannerResponse(
                    id = banner.id!!,
                    title = banner.title,
                    description = banner.description,
                    imageUrl = banner.imageUrl,
                    actionType = banner.actionType,
                    actionId = banner.actionId,
                    displayOrder = banner.displayOrder
                )
            }
    }
}