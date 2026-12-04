package com.example.appsalud.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appsalud.viewModel.AppSaludViewModel
import com.example.appsalud.viewModel.SaludViewModel
import com.example.appsalud.views.AddView
import com.example.appsalud.views.DetalleView
import com.example.appsalud.views.EditView
import com.example.appsalud.views.HomeView
import com.example.appsalud.views.OnBoardingView
import com.example.appsalud.views.RegistrosView
import com.example.appsalud.views.SplashScreen

object Routes
{
    const val HOME = "Home"
    const val REGISTROS = "Registros"
    const val ADD = "AddView"
    const val DETALLE = "Detalle/{id}"
    const val EDIT = "EditView/{id}"
    const val SPLASH = "SplashScreen"
    const val ONBOARDING = "OnBoarding"

    fun detalle(id: Long) = "Detalle/$id"
    fun edit(id: Long) = "EditView/$id"
}

@Composable
fun NavManager(viewModel: SaludViewModel, appSaludViewModel: AppSaludViewModel)
{
    val navController = rememberNavController()
    val argId = listOf(navArgument("id") { type = NavType.LongType })

    NavHost(navController = navController, startDestination = Routes.SPLASH)
    {
        composable(Routes.SPLASH)
        {
            SplashScreen(navController)
        }
        composable(Routes.ONBOARDING)
        {
            OnBoardingView(navController)
        }
        composable(Routes.HOME)
        {
            HomeView(navController, viewModel)
        }
        composable(Routes.REGISTROS)
        {
            RegistrosView(navController, viewModel)
        }
        composable(Routes.ADD)
        {
            AddView(navController, viewModel)
        }
        composable(Routes.DETALLE, arguments = argId)
        {
            val id = it.arguments?.getLong("id") ?: 0L
            DetalleView(navController, viewModel, id)
        }
        composable(Routes.EDIT, arguments = argId)
        {
            val id = it.arguments?.getLong("id") ?: 0L
            EditView(navController, viewModel, id)
        }
    }
}