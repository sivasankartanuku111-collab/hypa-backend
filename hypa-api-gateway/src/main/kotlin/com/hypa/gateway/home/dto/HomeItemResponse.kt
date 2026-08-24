package com.hypa.gateway.home.dto

data class HomeItemResponse(

    /**
     * Unique identifier of the item.
     *
     * Examples:
     * category ID
     * service ID
     * agent ID
     * booking ID
     */
    val id: String,

    /**
     * Defines what this item represents.
     *
     * Examples:
     * CATEGORY
     * SERVICE
     * AGENT
     * BOOKING
     */
    val type: String,

    /**
     * Main display title.
     */
    val title: String,

    /**
     * Optional secondary information.
     */
    val subtitle: String? = null,

    /**
     * Image displayed by the client.
     */
    val imageUrl: String? = null,

    /**
     * Optional rating.
     */
    val rating: Double? = null,

    /**
     * Optional number of reviews.
     */
    val reviewCount: Int? = null,

    /**
     * Optional distance from user's current location.
     */
    val distanceKm: Double? = null,

    /**
     * Optional price information.
     */
    val price: Double? = null,

    /**
     * Optional price display text.
     *
     * Example:
     * "₹499"
     * "From ₹299"
     */
    val priceLabel: String? = null,

    /**
     * Navigation to be performed when
     * the user taps the item.
     */
    val navigation: NavigationResponse? = null,

    /**
     * Extra information that can be added
     * in future without changing the model.
     */
    val metadata: Map<String, String> = emptyMap()
)