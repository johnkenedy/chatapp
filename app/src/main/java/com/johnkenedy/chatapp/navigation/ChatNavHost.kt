package com.johnkenedy.chatapp.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

const val SPLASH_ROUTE = "splash"
const val SIGN_IN_ROUTE = "sign_in"
const val SIGN_UP_ROUTE = "sign_up"


@Composable
fun ChatNavHost() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = SPLASH_ROUTE) {
        composable(SPLASH_ROUTE) {
            Text(text = "Splash Screen")
        }
        composable(SIGN_IN_ROUTE) {  }
        composable(SIGN_UP_ROUTE) {  }
    }
}