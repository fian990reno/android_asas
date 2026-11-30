package com.example.myapplication.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String = "", val icon: ImageVector? = null) {
    // User Screens
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Catalog : Screen("catalog", "Discover", Icons.Default.Explore)
    object GameFinder : Screen("game_finder", "Finder", Icons.Default.AutoAwesome)
    object Wishlist : Screen("wishlist", "Wishlist", Icons.Default.Favorite)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)

    // Secondary / Detail Screens
    object GameDetail : Screen("game_detail/{gameId}") {
        fun createRoute(gameId: Int) = "game_detail/$gameId"
    }
    object Countdown : Screen("countdown/{gameId}") {
        fun createRoute(gameId: Int) = "countdown/$gameId"
    }
    object Login : Screen("login")
    object Register : Screen("register")

    // Admin Screens
    object AdminDashboard : Screen("admin_dashboard", "Dashboard", Icons.Default.Dashboard)
    object AdminGames : Screen("admin_games", "Games")
    object AdminGameForm : Screen("admin_game_form?gameId={gameId}") {
        fun createRoute(gameId: Int? = null) = if (gameId != null) "admin_game_form?gameId=$gameId" else "admin_game_form"
    }
    object AdminCategories : Screen("admin_categories", "Categories")
    object AdminHomepage : Screen("admin_homepage", "Homepage")
    object AdminUsers : Screen("admin_users", "Users")
    object AdminReports : Screen("admin_reports", "Reports")
}

val userBottomNavItems = listOf(
    Screen.Home,
    Screen.Catalog,
    Screen.GameFinder,
    Screen.Wishlist,
    Screen.Profile
)
