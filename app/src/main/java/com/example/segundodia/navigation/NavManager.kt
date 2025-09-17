package com.example.segundodia.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import com.example.segundodia.view.HomeView
import com.example.segundodia.view.DetailsView

@Composable
fun NavManager(){
    val navController: NavHostController = rememberNavController()
    NavHost(navController = navController, startDestination = "Home"){
        composable("Home"){
            HomeView(navController)
        }
        composable("Detailview"){
            DetailsView(navController)
        }
    }
}
