package com.example.splash_feature

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

fun NavGraphBuilder.splashScreen(navigateToHome: () -> Unit) {
    composable("splash") {
        SplashScreen(navigateToHome = navigateToHome)
    }
}