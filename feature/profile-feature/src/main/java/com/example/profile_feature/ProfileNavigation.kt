package com.example.profile_feature

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

fun NavGraphBuilder.profileScreen(onBackStack: () -> Unit) {
    composable(
        route = "profile/{userId}",
        arguments = listOf(
            navArgument("userId") { type = NavType.StringType }
        )
    ) { backStackEntry ->
        val userId = backStackEntry.arguments?.getString("userId") ?: "Unknown Id"
        ProfileScreen(
            userId = userId,
            onBackStack = onBackStack
        )
    }
}