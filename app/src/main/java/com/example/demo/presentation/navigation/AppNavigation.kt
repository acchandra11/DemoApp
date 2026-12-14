package com.example.demo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.demo.presentation.user_details.UserDetailScreen
import com.example.demo.presentation.users.UsersScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.UserList.route
    ) {

        composable(
            route = Screen.UserList.route
        ) {

            UsersScreen(
                onUserClick = { userId ->
                    navController.navigate(
                        Screen.UserDetails.createRoute(userId)
                    )
                }
            )
        }

        composable(
            route = Screen.UserDetails.route,
            arguments = listOf(
                navArgument("userId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val userId = backStackEntry.arguments
                ?.getInt("userId") ?: 0

            UserDetailScreen(
                userId = userId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}