package com.hypa.backend.banner.repository

import com.hypa.backend.banner.entity.Banner
import org.springframework.data.jpa.repository.JpaRepository

interface BannerRepository : JpaRepository<Banner, Long> {

    fun findAllByActiveTrueOrderByDisplayOrderAsc(): List<Banner>

}