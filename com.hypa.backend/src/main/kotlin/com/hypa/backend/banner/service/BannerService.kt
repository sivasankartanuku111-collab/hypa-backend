package com.hypa.backend.banner.service

import com.hypa.backend.banner.dto.BannerResponse
import com.hypa.backend.banner.dto.CreateBannerRequest

interface BannerService {

    fun create(request: CreateBannerRequest): BannerResponse

    fun getAll(): List<BannerResponse>

    fun delete(id: Long)

}