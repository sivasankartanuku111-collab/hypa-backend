package com.hypa.gateway.home

import com.hypa.gateway.home.dto.HomeItemResponse
import com.hypa.gateway.home.dto.HomeSectionResponse
import org.springframework.stereotype.Service

import com.hypa.gateway.home.dto.LocationResponse
import com.hypa.gateway.home.dto.NavigationResponse
import com.hypa.gateway.home.dto.NotificationResponse
import com.hypa.gateway.home.dto.SearchResponse
import com.hypa.gateway.home.dto.TopBarResponse
import com.hypa.gateway.home.dto.WalletResponse


@Service
class HomeService(
    private val userClient: UserClient,
    private val agentClient: AgentClient
) {

    fun getHome(
        userId: Long,
        latitude: Double?,
        longitude: Double?
    ): HomeResponse {

        // =========================================================
        // USER
        // =========================================================

        val user = userClient.getUser(userId)

        // =========================================================
        // HOME DATA
        // =========================================================

        val banners = agentClient.getBanners()

        val categories = agentClient.getCategories()

        val recommendedAgents =
            agentClient.getRecommendedAgents(
                latitude = latitude,
                longitude = longitude
            )

        val nearbyAgents =
            agentClient.getNearbyAgents(
                latitude = latitude,
                longitude = longitude
            )

        // =========================================================
        // TOP BAR
        // =========================================================

        val topBar =
            TopBarResponse(
                greeting = getGreeting(),
                userName = user.fullName,
                location = buildLocation(
                    latitude = latitude,
                    longitude = longitude
                ),
                profileImage = user.profileImageUrl ?: "",
                notificationCount = 0,
                notification = NavigationResponse(
                    route = "/notifications"
                )
            )

        // =========================================================
        // SEARCH
        // =========================================================

        val search =
            SearchResponse(
                placeholder = "What service do you need?",
                aiTitle = "Ask HYPa AI",
                aiSubtitle = "Tell us what you need",
                quickBookTitle = "Quick Book",
                quickBookSubtitle = "Book an assistant instantly",
                navigation = NavigationResponse(
                    route = "/search"
                ),
                aiNavigation = NavigationResponse(
                    route = "/ai"
                )
            )

        // =========================================================
        // SECTIONS
        // =========================================================

        val sections =
            mutableListOf<HomeSectionResponse>()

        // =========================================================
        // 1. CATEGORIES
        // =========================================================

        if (categories.isNotEmpty()) {

            val categoryItems =
                categories.map { category ->

                    HomeItemResponse(
                        id = category.id.toString(),
                        type = "CATEGORY",
                        title = category.name,
                        subtitle = null,
                        imageUrl = category.iconUrl,
                        rating = null,
                        reviewCount = null,
                        distanceKm = null,
                        price = null,
                        priceLabel = null,
                        navigation = NavigationResponse(
                            route = "/categories/${category.id}"
                        ),
                        metadata = emptyMap()
                    )
                }

            sections.add(
                HomeSectionResponse(
                    id = "home_categories",
                    type = "CATEGORIES",
                    title = "What do you need help with?",
                    subtitle = "Choose a service",
                    displayOrder = 1,
                    showViewAll = true,
                    viewAllNavigation = NavigationResponse(
                        route = "/categories"
                    ),
                    items = categoryItems
                )
            )
        }

        // =========================================================
        // 2. RECOMMENDED AGENTS
        // =========================================================

        if (recommendedAgents.isNotEmpty()) {

            val recommendedItems =
                recommendedAgents.map { agent ->

                    HomeItemResponse(
                        id = agent.id.toString(),
                        type = "AGENT",
                        title = agent.name,
                        subtitle = null,
                        imageUrl = agent.profileImage,
                        rating = agent.rating,
                        reviewCount = agent.skills.size,
                        distanceKm = null,
                        price = null,
                        priceLabel = null,
                        navigation = NavigationResponse(
                            route = "/agents/${agent.id}"
                        ),
                        metadata = emptyMap()
                    )
                }

            sections.add(
                HomeSectionResponse(
                    id = "recommended_agents",
                    type = "RECOMMENDED_AGENTS",
                    title = "Recommended for You",
                    subtitle = "Assistants we think you'll like",
                    displayOrder = 2,
                    showViewAll = true,
                    viewAllNavigation = NavigationResponse(
                        route = "/agents/recommended"
                    ),
                    items = recommendedItems
                )
            )
        }

        // =========================================================
        // 3. NEARBY AGENTS
        // =========================================================

        if (nearbyAgents.isNotEmpty()) {

            val nearbyItems =
                nearbyAgents.map { agent ->

                    HomeItemResponse(
                        id = agent.id.toString(),
                        type = "AGENT",
                        title = agent.name,
                        subtitle = null,
                        imageUrl = agent.profileImage,
                        rating = agent.rating,
                        reviewCount = agent.skills.size,
                        distanceKm = agent.distance,
                        price = null,
                        priceLabel = null,
                        navigation = NavigationResponse(
                            route = "/agents/${agent.id}"
                        ),
                        metadata = emptyMap()
                    )
                }

            sections.add(
                HomeSectionResponse(
                    id = "nearby_agents",
                    type = "NEARBY_AGENTS",
                    title = "Assistants Near You",
                    subtitle = "Available around your location",
                    displayOrder = 3,
                    showViewAll = true,
                    viewAllNavigation = NavigationResponse(
                        route = "/agents/nearby"
                    ),
                    items = nearbyItems
                )
            )
        }

        // =========================================================
        // SORT
        // =========================================================

        sections.sortBy {
            it.displayOrder
        }

        // =========================================================
        // FINAL RESPONSE
        // =========================================================

        return HomeResponse(
            topBar = topBar,
            search = search,
            banners = banners,
            sections = sections
        )
    }

    // =============================================================
    // GREETING
    // =============================================================

    private fun getGreeting(): String {

        val hour =
            java.time.LocalTime.now().hour

        return when {

            hour < 12 ->
                "Good Morning"

            hour < 17 ->
                "Good Afternoon"

            else ->
                "Good Evening"
        }
    }

    // =============================================================
    // LOCATION
    // =============================================================

    private fun buildLocation(
        latitude: Double?,
        longitude: Double?
    ): String {

        if (
            latitude == null ||
            longitude == null
        ) {
            return "Select your location"
        }

        return "$latitude, $longitude"
    }
}