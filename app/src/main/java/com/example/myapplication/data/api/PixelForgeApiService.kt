package com.example.myapplication.data.api

import com.example.myapplication.data.dto.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface PixelForgeApiService {

    // Authentication
    @POST("register")
    suspend fun register(@Body request: RegisterRequestDto): Response<AuthResponseDto>

    @POST("login")
    suspend fun login(@Body request: LoginRequestDto): Response<AuthResponseDto>

    @POST("logout")
    suspend fun logout(): Response<GenericApiResponseDto<Unit>>

    @GET("user/profile")
    suspend fun getProfile(): Response<GenericApiResponseDto<UserDto>>

    // Public Games & Catalog
    @GET("games")
    suspend fun getGames(
        @Query("search") search: String? = null,
        @Query("category_id") categoryId: Int? = null,
        @Query("status") status: String? = null,
        @Query("sort_by") sortBy: String? = null,
        @Query("page") page: Int? = 1
    ): Response<GenericApiResponseDto<List<GameDto>>>

    @GET("games/featured")
    suspend fun getFeaturedGames(): Response<GenericApiResponseDto<List<GameDto>>>

    @GET("games/latest")
    suspend fun getLatestReleases(): Response<GenericApiResponseDto<List<GameDto>>>

    @GET("games/upcoming")
    suspend fun getUpcomingReleases(): Response<GenericApiResponseDto<List<GameDto>>>

    @GET("games/{id}")
    suspend fun getGameDetail(@Path("id") id: Int): Response<GenericApiResponseDto<GameDto>>

    @GET("games/{id}/related")
    suspend fun getRelatedGames(@Path("id") id: Int): Response<GenericApiResponseDto<List<GameDto>>>

    @POST("games/recommendations")
    suspend fun getRecommendations(@Body request: RecommendationRequestDto): Response<GenericApiResponseDto<List<GameDto>>>

    // Categories
    @GET("categories")
    suspend fun getCategories(): Response<GenericApiResponseDto<List<CategoryDto>>>

    // Wishlist
    @GET("wishlist")
    suspend fun getWishlist(): Response<GenericApiResponseDto<List<GameDto>>>

    @POST("wishlist/{gameId}")
    suspend fun toggleWishlist(@Path("gameId") gameId: Int): Response<WishlistToggleResponseDto>

    // Admin Endpoints
    @GET("admin/dashboard")
    suspend fun getAdminDashboard(): Response<GenericApiResponseDto<AdminDashboardDto>>

    @GET("admin/reports")
    suspend fun getAdminReports(): Response<GenericApiResponseDto<AdminReportsDto>>

    @GET("admin/users")
    suspend fun getAdminUsers(): Response<GenericApiResponseDto<List<UserDto>>>

    @POST("admin/categories")
    suspend fun createCategory(@Body category: CategoryDto): Response<GenericApiResponseDto<CategoryDto>>

    @PUT("admin/categories/{id}")
    suspend fun updateCategory(@Path("id") id: Int, @Body category: CategoryDto): Response<GenericApiResponseDto<CategoryDto>>

    @DELETE("admin/categories/{id}")
    suspend fun deleteCategory(@Path("id") id: Int): Response<GenericApiResponseDto<Unit>>

    @Multipart
    @POST("admin/games")
    suspend fun createGame(
        @Part("title") title: RequestBody,
        @Part("description") description: RequestBody,
        @Part("category_id") categoryId: RequestBody,
        @Part("status") status: RequestBody,
        @Part("release_date") releaseDate: RequestBody?,
        @Part("developer") developer: RequestBody?,
        @Part("external_link") externalLink: RequestBody?,
        @Part("is_featured") isFeatured: RequestBody?,
        @Part("genre") genre: RequestBody?,
        @Part("mood") mood: RequestBody?,
        @Part("gameplay_style") gameplayStyle: RequestBody?,
        @Part coverImage: MultipartBody.Part?,
        @Part screenshots: List<MultipartBody.Part>?
    ): Response<GenericApiResponseDto<GameDto>>

    @Multipart
    @POST("admin/games/{id}") // Using POST with _method=PUT or Direct POST for multipart
    suspend fun updateGame(
        @Path("id") id: Int,
        @Part("_method") method: RequestBody,
        @Part("title") title: RequestBody,
        @Part("description") description: RequestBody,
        @Part("category_id") categoryId: RequestBody,
        @Part("status") status: RequestBody,
        @Part("release_date") releaseDate: RequestBody?,
        @Part("developer") developer: RequestBody?,
        @Part("external_link") externalLink: RequestBody?,
        @Part("is_featured") isFeatured: RequestBody?,
        @Part("genre") genre: RequestBody?,
        @Part("mood") mood: RequestBody?,
        @Part("gameplay_style") gameplayStyle: RequestBody?,
        @Part coverImage: MultipartBody.Part?,
        @Part screenshots: List<MultipartBody.Part>?
    ): Response<GenericApiResponseDto<GameDto>>

    @DELETE("admin/games/{id}")
    suspend fun deleteGame(@Path("id") id: Int): Response<GenericApiResponseDto<Unit>>

    @GET("admin/homepage")
    suspend fun getHomepageSettings(): Response<GenericApiResponseDto<HomepageSettingsDto>>

    @Multipart
    @POST("admin/homepage")
    suspend fun updateHomepageSettings(
        @Part("hero_title") heroTitle: RequestBody,
        @Part("hero_description") heroDescription: RequestBody,
        @Part("featured_game_ids") featuredGameIds: RequestBody,
        @Part heroBanner: MultipartBody.Part?
    ): Response<GenericApiResponseDto<HomepageSettingsDto>>
}
