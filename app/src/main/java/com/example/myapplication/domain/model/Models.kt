package com.example.myapplication.domain.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val role: String = "user"
) {
    val isAdmin: Boolean get() = role.lowercase() == "admin"
}

data class Category(
    val id: Int,
    val name: String,
    val gamesCount: Int = 0
)

data class Screenshot(
    val id: Int? = null,
    val imageUrl: String
)

data class Game(
    val id: Int,
    val title: String,
    val description: String = "",
    val categoryId: Int? = null,
    val categoryName: String = "Indie",
    val coverImage: String = "",
    val screenshots: List<Screenshot> = emptyList(),
    val status: String = "released", // "released" | "upcoming"
    val releaseDate: String? = null,
    val rating: Double = 4.5,
    val reviewCount: Int = 0,
    val developer: String = "PixelForge Studio",
    val externalLink: String? = null,
    val isFeatured: Boolean = false,
    val isWishlisted: Boolean = false,
    val genre: String = "Action",
    val mood: String = "Challenging",
    val gameplayStyle: String = "Exploration"
) {
    val isUpcoming: Boolean get() = status.lowercase() == "upcoming"
}

data class AdminDashboardStats(
    val totalGames: Int,
    val totalCategories: Int,
    val totalUsers: Int,
    val releasedGames: Int,
    val upcomingGames: Int,
    val totalWishlists: Int,
    val recentGames: List<Game>,
    val recentUsers: List<User>
)

data class HomepageSettings(
    val heroTitle: String,
    val heroDescription: String,
    val heroBannerUrl: String?,
    val featuredGameIds: List<Int>
)

data class AdminReports(
    val totalVisitors: Int,
    val totalDownloads: Int,
    val totalUsers: Int,
    val categoryDistribution: Map<String, Int>,
    val monthlyStats: Map<String, Int>
)
