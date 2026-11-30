package com.example.myapplication.data.repository

import com.example.myapplication.data.api.PixelForgeApiService
import com.example.myapplication.domain.model.AdminDashboardStats
import com.example.myapplication.domain.model.AdminReports
import com.example.myapplication.domain.model.Category
import com.example.myapplication.domain.model.Game
import com.example.myapplication.domain.model.HomepageSettings
import com.example.myapplication.domain.model.User

class AdminRepository(
    private val apiService: PixelForgeApiService,
    private val gameRepository: GameRepository
) {

    private val mockUsers = mutableListOf(
        User(1, "Admin User", "admin@pixelforge.com", "admin"),
        User(2, "Alice Smith", "alice@example.com", "user"),
        User(3, "Bob Johnson", "bob@example.com", "user"),
        User(4, "Charlie Brown", "charlie@example.com", "user")
    )

    private val mockCategories = mutableListOf(
        Category(1, "Action RPG", 5),
        Category(2, "Sci-Fi", 4),
        Category(3, "Adventure", 6),
        Category(4, "Strategy", 3)
    )

    private var mockHomepage = HomepageSettings(
        heroTitle = "Play. Explore. Discover.",
        heroDescription = "A curated collection of indie games from passionate developers worldwide.",
        heroBannerUrl = null,
        featuredGameIds = listOf(1, 2)
    )

    suspend fun getDashboardStats(): AdminDashboardStats {
        val games = gameRepository.getGames()
        val released = games.count { !it.isUpcoming }
        val upcoming = games.count { it.isUpcoming }

        return AdminDashboardStats(
            totalGames = games.size,
            totalCategories = mockCategories.size,
            totalUsers = mockUsers.size,
            releasedGames = released,
            upcomingGames = upcoming,
            totalWishlists = 412,
            recentGames = games.take(3),
            recentUsers = mockUsers.take(3)
        )
    }

    suspend fun getUsers(): List<User> = mockUsers

    suspend fun getCategories(): List<Category> = mockCategories

    suspend fun addCategory(name: String): Category {
        val newCategory = Category(id = mockCategories.size + 1, name = name, gamesCount = 0)
        mockCategories.add(newCategory)
        return newCategory
    }

    suspend fun deleteCategory(id: Int): Boolean {
        return mockCategories.removeIf { it.id == id }
    }

    suspend fun getHomepageSettings(): HomepageSettings = mockHomepage

    suspend fun updateHomepageSettings(title: String, description: String): HomepageSettings {
        mockHomepage = mockHomepage.copy(heroTitle = title, heroDescription = description)
        return mockHomepage
    }

    suspend fun getReports(): AdminReports {
        return AdminReports(
            totalVisitors = 12450,
            totalDownloads = 3890,
            totalUsers = mockUsers.size,
            categoryDistribution = mapOf("Action RPG" to 45, "Sci-Fi" to 30, "Adventure" to 25),
            monthlyStats = mapOf("Jan" to 1200, "Feb" to 1500, "Mar" to 1800)
        )
    }
}
