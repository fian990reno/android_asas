package com.example.myapplication.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.core.theme.CardSurface
import com.example.myapplication.core.theme.MainBackground
import com.example.myapplication.core.theme.MainText
import com.example.myapplication.core.theme.MutedText
import com.example.myapplication.core.theme.PrimaryAccent
import com.example.myapplication.core.theme.SecondaryBackground

@Composable
fun PixelForgeMainApp(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Hide bottom bar on login/register or admin routes if needed
    val showBottomBar = userBottomNavItems.any { it.route == currentRoute }

    Scaffold(
        containerColor = MainBackground,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = SecondaryBackground,
                    contentColor = MainText,
                    tonalElevation = 8.dp
                ) {
                    userBottomNavItems.forEach { screen ->
                        val selected = currentRoute == screen.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = {
                                screen.icon?.let { iconVector ->
                                    Icon(
                                        imageVector = iconVector,
                                        contentDescription = screen.title
                                    )
                                }
                            },
                            label = { Text(text = screen.title) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PrimaryAccent,
                                selectedTextColor = PrimaryAccent,
                                indicatorColor = CardSurface,
                                unselectedIconColor = MutedText,
                                unselectedTextColor = MutedText
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                // Placeholder screen for Home
                PlaceholderScreen(title = "PixelForge Home")
            }
            composable(Screen.Catalog.route) {
                PlaceholderScreen(title = "Game Discover Catalog")
            }
            composable(Screen.GameFinder.route) {
                PlaceholderScreen(title = "Find Your Next Game")
            }
            composable(Screen.Wishlist.route) {
                PlaceholderScreen(title = "My Wishlist")
            }
            composable(Screen.Profile.route) {
                PlaceholderScreen(title = "User Profile & Settings")
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.padding(16.dp),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(text = title, color = MainText)
    }
}
