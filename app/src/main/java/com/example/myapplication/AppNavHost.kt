package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.home_feature.homeScreen
import com.example.profile_feature.profileScreen
import com.example.splash_feature.splashScreen

@Composable
fun AppNavHost(
    navigationController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navigationController,
        startDestination = "splash"
    ) {
        splashScreen(
            navigateToHome = { navigationController.navigate("home") }
        )
        homeScreen(
            navigateToProfile = { userId ->
                navigationController.navigate("profile/$userId")
            }
        )
        profileScreen(
            onBackStack = { navigationController.popBackStack() }
        )
    }
}