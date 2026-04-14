package com.example.eatright

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.eatright.navigation.Screen
import com.example.eatright.ui.DetailsScreen
import com.example.eatright.ui.HomeScreen
import org.jetbrains.compose.resources.painterResource

@Composable
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            NavHost(
                navController = navController,
                startDestination = Screen.Home
            ) {
                composable<Screen.Home> {
                    HomeScreen(
                        onNavigateToDetails = {
                            navController.navigate(Screen.Details)
                        }
                    )
                }
                composable<Screen.Details> {
                    DetailsScreen(
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}