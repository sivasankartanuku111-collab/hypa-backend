package com.hypa.agent.repository.banner

import com.hypa.agent.entity.banner.Banner
import org.springframework.data.jpa.repository.JpaRepository

interface BannerRepository : JpaRepository<Banner, Long> {

    fun findByIsActiveTrueOrderByDisplayOrderAsc(): List<Banner>
}