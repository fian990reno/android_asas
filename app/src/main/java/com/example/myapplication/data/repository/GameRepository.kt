package com.example.myapplication.data.repository

import com.example.myapplication.data.api.PixelForgeApiService
import com.example.myapplication.data.dto.RecommendationRequestDto
import com.example.myapplication.domain.model.Category
import com.example.myapplication.domain.model.Game
import com.example.myapplication.domain.model.Screenshot

class GameRepository(
    private val apiService: PixelForgeApiService
) {
    private val wishlistSet = mutableSetOf<Int>(1, 3)

    private val mockCategories = listOf(
        Category(1, "All Games", 12),
        Category(2, "Action RPG", 5),
        Category(3, "Sci-Fi", 4),
        Category(4, "Adventure", 6),
        Category(5, "Strategy", 3)
    )

    private val mockGames = mutableListOf(
        Game(
            id = 1,
            title = "Cyber Odyssey 2099",
            description = "An immersive indie cyberpunk RPG set in a futuristic metropolis. Explore neon-lit alleyways, hack high-security corporate grids, and uncover deep secrets.",
            categoryName = "Sci-Fi",
            coverImage = "android.resource://com.example.myapplication/drawable/cover_game_1",
            screenshots = listOf(
                Screenshot(1, "android.resource://com.example.myapplication/drawable/hero_banner"),
                Screenshot(2, "android.resource://com.example.myapplication/drawable/about_banner")
            ),
            status = "released",
            rating = 4.9,
            reviewCount = 142,
            developer = "NeonByte Studios",
            isFeatured = true,
            isWishlisted = true,
            genre = "Sci-Fi",
            mood = "Challenging",
            gameplayStyle = "Exploration"
        ),
        Game(
            id = 2,
            title = "Shadow Blade: Reborn",
            description = "A fast-paced dark fantasy action platformer featuring high-precision sword combat, stealth mechanics, and intense boss fights.",
            categoryName = "Action RPG",
            coverImage = "android.resource://com.example.myapplication/drawable/cover_game_2",
            screenshots = listOf(
                Screenshot(1, "android.resource://com.example.myapplication/drawable/cover_game_2")
            ),
            status = "released",
            rating = 4.7,
            reviewCount = 98,
            developer = "ShadowCraft Games",
            isFeatured = false,
            isWishlisted = false,
            genre = "Action RPG",
            mood = "Dark",
            gameplayStyle = "Combat"
        ),
        Game(
            id = 3,
            title = "Starlight Horizons",
            description = "An epic space exploration and colony simulation game. Command your starship, voyage across uncharted solar systems, and forge galactic alliances.",
            categoryName = "Sci-Fi",
            coverImage = "android.resource://com.example.myapplication/drawable/cover_game_3",
            screenshots = listOf(
                Screenshot(1, "android.resource://com.example.myapplication/drawable/cover_game_3")
            ),
            status = "upcoming",
            releaseDate = "2025-06-15",
            rating = 4.8,
            reviewCount = 64,
            developer = "Astra Interactive",
            isFeatured = false,
            isWishlisted = true,
            genre = "Sci-Fi",
            mood = "Relaxing",
            gameplayStyle = "Exploration"
        ),
        Game(
            id = 4,
            title = "Neon Runner 2099",
            description = "High-velocity synthwave arcade runner with procedural levels, retro-futuristic visuals, and pulse-pounding electronic beats.",
            categoryName = "Action RPG",
            coverImage = "android.resource://com.example.myapplication/drawable/cover_game_4",
            status = "released",
            rating = 4.5,
            reviewCount = 53,
            developer = "RetroPulse Media",
            isFeatured = false,
            isWishlisted = false,
            genre = "Action RPG",
            mood = "Fast-paced",
            gameplayStyle = "Combat"
        ),
        Game(
            id = 5,
            title = "Chrono Chronicles",
            description = "Time-manipulating puzzle adventure where every past decision changes the future layout of ancient mystical ruins.",
            categoryName = "Adventure",
            coverImage = "android.resource://com.example.myapplication/drawable/cover_game_5",
            status = "upcoming",
            releaseDate = "2025-09-01",
            rating = 4.6,
            reviewCount = 37,
            developer = "Chrono Forge",
            isFeatured = false,
            isWishlisted = false,
            genre = "Adventure",
            mood = "Puzzling",
            gameplayStyle = "Exploration"
        )
    )

    suspend fun getCategories(): List<Category> {
        return try {
            val response = apiService.getCategories()
            if (response.isSuccessful && response.body()?.data != null) {
                response.body()!!.data!!.map { Category(it.id, it.name, it.gamesCount ?: 0) }
            } else mockCategories
        } catch (e: Exception) {
            mockCategories
        }
    }

    suspend fun getGames(search: String? = null, categoryId: Int? = null): List<Game> {
        return mockGames.map { g -> g.copy(isWishlisted = wishlistSet.contains(g.id)) }.filter { g ->
            (search.isNullOrBlank() || g.title.contains(search, ignoreCase = true) || g.genre.contains(search, ignoreCase = true)) &&
            (categoryId == null || categoryId == 1 || g.categoryName.equals(mockCategories.find { c -> c.id == categoryId }?.name, ignoreCase = true))
        }
    }

    suspend fun getFeaturedGames(): List<Game> {
        return getGames().filter { it.isFeatured }
    }

    suspend fun getLatestReleases(): List<Game> {
        return getGames().filter { !it.isUpcoming }
    }

    suspend fun getUpcomingReleases(): List<Game> {
        return getGames().filter { it.isUpcoming }
    }

    suspend fun getGameById(id: Int): Game? {
        return getGames().find { it.id == id } ?: mockGames.firstOrNull()
    }

    suspend fun getWishlist(): List<Game> {
        return getGames().filter { wishlistSet.contains(it.id) }
    }

    suspend fun toggleWishlist(gameId: Int): Boolean {
        if (wishlistSet.contains(gameId)) {
            wishlistSet.remove(gameId)
            return false
        } else {
            wishlistSet.add(gameId)
            return true
        }
    }

    suspend fun getRecommendations(genres: List<String>, moods: List<String>, styles: List<String>): List<Game> {
        return getGames().filter { g ->
            (genres.isEmpty() || genres.any { g.genre.contains(it, ignoreCase = true) }) ||
            (moods.isEmpty() || moods.any { g.mood.contains(it, ignoreCase = true) }) ||
            (styles.isEmpty() || styles.any { g.gameplayStyle.contains(it, ignoreCase = true) })
        }
    }
}
