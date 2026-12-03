package com.example.appsalud.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appsalud.viewModel.SaludViewModel

@Composable
fun NavManager(SaludVM: SaludViewModel, AppSaludVM: SaludViewModel){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Home"){
        composable("Home"){
            HomeView(navController, AppSaludVM)
        }
        composable("AddView"){
            AddView(navController, SaludVM, AppSaludVM)
        }
        composable("EditView/{id}", arguments = listOf(
            navArgument("id") { type = NavType.LongType }
        )){
            val id = it.arguments?.getLong("id") ?: 0
            EditView(navController, SaludVM, AppSaludVM, id)
        }
    }
}