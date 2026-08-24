package com.hypa.gateway.home

import com.hypa.gateway.home.dto.ActiveBookingResponse
import com.hypa.gateway.home.dto.AgentResponse
import com.hypa.gateway.home.dto.BannerResponse
import com.hypa.gateway.home.dto.BookingResponse
import com.hypa.gateway.home.dto.CategoryResponse
import com.hypa.gateway.home.dto.HomeSectionResponse
import com.hypa.gateway.home.dto.LocationResponse
import com.hypa.gateway.home.dto.NotificationResponse
import com.hypa.gateway.home.dto.SearchResponse
import com.hypa.gateway.home.dto.ServiceCategoryResponse
import com.hypa.gateway.home.dto.TopBarResponse
import com.hypa.gateway.home.dto.UserResponse
import com.hypa.gateway.home.dto.WalletResponse

data class HomeResponse(

    val topBar: TopBarResponse,

    val search: SearchResponse,

    val banners: List<BannerResponse>,

    val sections: List<HomeSectionResponse>
)