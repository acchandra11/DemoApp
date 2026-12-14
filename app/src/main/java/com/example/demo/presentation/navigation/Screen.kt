package com.example.demo.presentation.navigation

sealed class Screen(val route: String) {

    data object UserList :
        Screen("user_list")

    data object UserDetails :
        Screen("contact_details/{userId}") {

        fun createRoute(userId: Int): String {
            return "contact_details/$userId"
        }
    }
}