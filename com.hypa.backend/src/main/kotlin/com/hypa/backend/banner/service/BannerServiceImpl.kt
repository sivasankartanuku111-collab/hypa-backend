package com.hypa.backend.banner.service

import com.hypa.backend.banner.dto.BannerResponse
import com.hypa.backend.banner.dto.CreateBannerRequest
import com.hypa.backend.banner.entity.Banner
import com.hypa.backend.banner.mapper.toResponse
import com.hypa.backend.banner.repository.BannerRepository
import org.springframework.stereotype.Service

@Service
class BannerServiceImpl(
    private val repository: BannerRepository
) : BannerService {

    override fun create(request: CreateBannerRequest): BannerResponse {

        val banner = repository.save(

            Banner(
                title = request.title,
                subtitle = request.subtitle,
                imageUrl = request.imageUrl,
                actionType = request.actionType,
                actionValue = request.actionValue,
                displayOrder = request.displayOrder
            )
        )

        return banner.toResponse()
    }

    override fun getAll() =
        repository.findAllByActiveTrueOrderByDisplayOrderAsc()
            .map { it.toResponse() }

    override fun delete(id: Long) {
        repository.deleteById(id)
    }
}