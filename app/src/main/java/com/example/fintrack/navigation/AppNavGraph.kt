package com.example.fintrack.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fintrack.presentation.auth.SignInScreen
import com.example.fintrack.presentation.auth.SignUpScreen
import com.example.fintrack.presentation.dashboard.DashboardScreen
import com.example.fintrack.presentation.home.HomeScreen
import com.example.fintrack.presentation.splash.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController =
        rememberNavController()
){
    NavHost(
        navController = navController,
        startDestination = NavRoutes.HOME
    ) {
        // Keeping Splash route temporarily to avoid breaking potential links, 
        // but it's no longer the entry point.
        composable(
            route = NavRoutes.SPLASH
        ) {
            SplashScreen(
                onNavigate = {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(NavRoutes.SPLASH) { inclusive = true }
                    }
                }
            )
        }
        composable(
            route = NavRoutes.HOME
        ) {
            HomeScreen(
                onGetStartedClick = {
                    navController.navigate(
                        NavRoutes.SIGN_UP
                    )
                },
                onSignInClick = {
                    navController.navigate(
                        NavRoutes.SIGN_IN
                    )
                }
            )
        }
        composable(
            route = NavRoutes.SIGN_IN
        ) {
            SignInScreen(
                onSignUpClick = {
                    navController.navigate(
                        NavRoutes.SIGN_UP
                    )
                },
                onContinueClick = { _, _ ->
                    navController.navigate(
                        NavRoutes.DASHBOARD
                    )
                },
                onBackClick = {
                    navController.navigateUp()
                }
            )
        }
        composable(
            route = NavRoutes.SIGN_UP
        ) {
            SignUpScreen(
                onSignInClick = {
                    navController.navigate(
                        NavRoutes.SIGN_IN
                    )
                },
                onContinueClick = { _, _ ->
                    navController.navigate(
                        NavRoutes.DASHBOARD
                    )
                },
                onBackClick = {
                    navController.navigateUp()
                }
            )
        }
        composable(
            route = NavRoutes.DASHBOARD
        ) {
            DashboardScreen()
        }
    }
}