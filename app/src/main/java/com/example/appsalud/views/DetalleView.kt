package com.example.appsalud.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appsalud.components.MainIconButton
import com.example.appsalud.components.MainTopBar
import com.example.appsalud.components.VerdeSalud
import com.example.appsalud.components.formatearFecha
import com.example.appsalud.navigation.Routes
import com.example.appsalud.viewModel.SaludViewModel

@Composable
fun DetalleView(navController: NavController, viewModel: SaludViewModel, id: Long)
{
    val registros by viewModel.registros.collectAsState()
    val registro = registros.find { it.id == id }

    Scaffold(
        topBar = {
            MainTopBar(
                title = "Registro del día:",
                onBack = { navController.popBackStack() },
                actions = {
                    if(registro != null)
                    {
                        MainIconButton(Icons.Default.Edit, "Editar") {
                            navController.navigate(Routes.edit(registro.id))
                        }
                        MainIconButton(Icons.Default.Delete, "Eliminar") {
                            viewModel.eliminar(registro)
                            navController.popBackStack()
                        }
                    }
                }
            )
        }
    ) { padding ->
        if(registro != null)
        {
            Card(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxWidth()
                    .fillMaxHeight(0.5f),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            )
            {
                Column(modifier = Modifier.fillMaxSize())
                {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(VerdeSalud)
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    )
                    {
                        Text(
                            text = registro.fechaRegistro.formatearFecha(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.SpaceEvenly
                    )
                    {
                        DatoGrande(
                            "Presión arterial",
                            "${registro.presionSistolica}/${registro.presionDiastolica}",
                            "mmHg"
                        )
                        HorizontalDivider()
                        DatoGrande("Diabetes (glucosa)", "${registro.glucosa}", "mg/dL")
                        HorizontalDivider()
                        DatoGrande("Oxigenación", "${registro.oxigenacion}", "%")
                    }
                }
            }
        }
    }
}

@Composable
private fun DatoGrande(etiqueta: String, valor: String, unidad: String)
{
    Column{
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(verticalAlignment = Alignment.Bottom)
        {
            Text(
                text = valor,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = unidad,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
    }
}
