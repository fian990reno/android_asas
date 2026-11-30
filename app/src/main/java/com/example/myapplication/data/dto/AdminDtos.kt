package com.example.myapplication.data.dto

import com.google.gson.annotations.SerializedName

data class AdminDashboardDto(
    @SerializedName("total_games") val totalGames: Int = 0,
    @SerializedName("total_categories") val totalCategories: Int = 0,
    @SerializedName("total_users") val totalUsers: Int = 0,
    @SerializedName("released_games") val releasedGames: Int = 0,
    @SerializedName("upcoming_games") val upcomingGames: Int = 0,
    @SerializedName("total_wishlists") val totalWishlists: Int = 0,
    @SerializedName("recent_games") val recentGames: List<GameDto> = emptyList(),
    @SerializedName("recent_users") val recentUsers: List<UserDto> = emptyList()
)

data class HomepageSettingsDto(
    @SerializedName("hero_title") val heroTitle: String = "Play. Explore. Discover.",
    @SerializedName("hero_description") val heroDescription: String = "A curated collection of indie games from passionate developers.",
    @SerializedName("hero_banner_url") val heroBannerUrl: String? = null,
    @SerializedName("featured_game_ids") val featuredGameIds: List<Int> = emptyList()
)

data class AdminReportsDto(
    @SerializedName("total_visitors") val totalVisitors: Int = 0,
    @SerializedName("total_downloads") val totalDownloads: Int = 0,
    @SerializedName("total_users") val totalUsers: Int = 0,
    @SerializedName("category_distribution") val categoryDistribution: Map<String, Int> = emptyMap(),
    @SerializedName("monthly_stats") val monthlyStats: Map<String, Int> = emptyMap()
)
