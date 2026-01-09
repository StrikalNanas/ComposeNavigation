package com.example.home_feature

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

fun NavGraphBuilder.homeScreen(navigateToProfile: (String) -> Unit) {
    composable("home") {
        HomeScreen(navigateToProfile = navigateToProfile)
    }
}