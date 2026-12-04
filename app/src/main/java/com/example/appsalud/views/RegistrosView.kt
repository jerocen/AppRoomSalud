package com.example.appsalud.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appsalud.components.FloatButton
import com.example.appsalud.components.MainTopBar
import com.example.appsalud.components.RegistroCard
import com.example.appsalud.navigation.Routes
import com.example.appsalud.viewModel.SaludViewModel

@Composable
fun RegistrosView(navController: NavController, viewModel: SaludViewModel)
{
    val registros by viewModel.registros.collectAsState()

    Scaffold(
        topBar = { MainTopBar("Todos los registros", onBack = { navController.popBackStack() }) },
        floatingActionButton = {
            FloatButton(Icons.Default.Add, "Agregar registro")
            {
                navController.navigate(Routes.ADD)
            }
        }
    ) { padding ->
        if(registros.isEmpty())
        {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            )
            {
                Text("Aún no hay registros")
            }
        }
        else
        {
            LazyColumn(
                modifier = Modifier.padding(padding),
                contentPadding = PaddingValues(top = 8.dp, bottom = 88.dp)
            )
            {
                items(registros, key = { it.id }) { registro ->
                    RegistroCard(registro)
                    {
                        navController.navigate(Routes.detalle(registro.id))
                    }
                }
            }
        }
    }
}
