package com.example.myapplication.data.dto

import com.google.gson.annotations.SerializedName

data class CategoryDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("slug") val slug: String? = null,
    @SerializedName("games_count") val gamesCount: Int? = 0
)

data class ScreenshotDto(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("game_id") val gameId: Int? = null,
    @SerializedName("image_url") val imageUrl: String
)

data class GameDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("slug") val slug: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("category_id") val categoryId: Int? = null,
    @SerializedName("category") val category: CategoryDto? = null,
    @SerializedName("cover_image") val coverImage: String? = null,
    @SerializedName("screenshots") val screenshots: List<ScreenshotDto>? = emptyList(),
    @SerializedName("status") val status: String? = "released", // released, upcoming
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("rating") val rating: Double? = 0.0,
    @SerializedName("review_count") val reviewCount: Int? = 0,
    @SerializedName("developer") val developer: String? = "PixelForge Studio",
    @SerializedName("external_link") val externalLink: String? = null,
    @SerializedName("is_featured") val isFeatured: Boolean? = false,
    @SerializedName("is_wishlisted") val isWishlisted: Boolean? = false,
    @SerializedName("genre") val genre: String? = null,
    @SerializedName("mood") val mood: String? = null,
    @SerializedName("gameplay_style") val gameplayStyle: String? = null
)

data class RecommendationRequestDto(
    @SerializedName("genres") val genres: List<String> = emptyList(),
    @SerializedName("moods") val moods: List<String> = emptyList(),
    @SerializedName("styles") val styles: List<String> = emptyList()
)

data class WishlistToggleResponseDto(
    @SerializedName("status") val status: String? = "success",
    @SerializedName("message") val message: String? = null,
    @SerializedName("is_wishlisted") val isWishlisted: Boolean = false
)
