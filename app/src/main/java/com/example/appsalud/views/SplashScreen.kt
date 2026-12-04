package com.example.appsalud.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appsalud.R
import com.example.appsalud.StoreBoarding
import com.example.appsalud.navigation.Routes
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController)
{
    val context = LocalContext.current
    val store = StoreBoarding(context)
    val isBoardingCompleted by store.getBoarding.collectAsState(initial = false)

    LaunchedEffect(Unit)
    {
        delay(2000L)
        val destination = if (isBoardingCompleted) "Home" else "OnBoarding"

        navController.navigate(destination)
        {
            popUpTo(Routes.SPLASH) { inclusive = true }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
    {
        Image(
            painter = painterResource(id = R.drawable.logo_app_salud),
            contentDescription = "Logo AppSalud",
            modifier = Modifier.size(160.dp)
        )
        Text(
            text = "AppSalud",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
    }
}