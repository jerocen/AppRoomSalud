package com.example.appsalud.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appsalud.components.EstadoBanner
import com.example.appsalud.components.FloatButton
import com.example.appsalud.components.LineaDato
import com.example.appsalud.components.MainIconButton
import com.example.appsalud.components.MainTopBar
import com.example.appsalud.model.Promedio
import com.example.appsalud.model.estado
import com.example.appsalud.navigation.Routes
import com.example.appsalud.viewModel.SaludViewModel
import java.util.Locale

@Composable
fun HomeView(navController: NavController, viewModel: SaludViewModel)
{
    val general by viewModel.promedioGeneral.collectAsState()
    val quinceDias by viewModel.promedio15Dias.collectAsState()
    val estado = quinceDias.estado()

    Scaffold(
        topBar = {
            MainTopBar(
                title = "App Salud",
                actions = {
                    MainIconButton(Icons.Default.Info, "Ver introducción") {
                        navController.navigate(Routes.ONBOARDING)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatButton(Icons.AutoMirrored.Filled.ArrowForward, "Ver registros") {
                navController.navigate(Routes.REGISTROS)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        )
        {
            EstadoBanner(estado)

            Spacer(Modifier.height(24.dp))

            Text(
                text = "PROMEDIO GENERAL:",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(16.dp))
            ResumenPromedio(general)

            Spacer(Modifier.height(32.dp))

            Card(modifier = Modifier.fillMaxWidth())
            {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Promedio de los últimos 15 días:", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    ResumenPromedio(quinceDias)
                }
            }

            Spacer(Modifier.height(80.dp))
        }
    }
}

@Composable
private fun ResumenPromedio(promedio: Promedio?)
{
    if(promedio == null)
    {
        Text("Sin registros")
        return
    }
    LineaDato("Presión arterial", "${promedio.sistolica}/${promedio.diastolica} mmHg")
    LineaDato("Diabetes", String.format(Locale.getDefault(), "%.1f mg/dL", promedio.glucosa))
    LineaDato("Oxigenación de sangre", "${promedio.oxigenacion} %")
}
