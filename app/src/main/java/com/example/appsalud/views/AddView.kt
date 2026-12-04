package com.example.appsalud.views

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.appsalud.components.FormularioRegistro
import com.example.appsalud.components.MainTopBar
import com.example.appsalud.model.Salud
import com.example.appsalud.viewModel.SaludViewModel

@Composable
fun AddView(navController: NavController, viewModel: SaludViewModel)
{
    Scaffold(
        topBar = { MainTopBar("Agregar registro", onBack = { navController.popBackStack() }) }
    ) { padding ->
        FormularioRegistro(
            inicial = null,
            textoBoton = "Insertar",
            modifier = Modifier.padding(padding)
        ) { sis, dia, glucosa, oxigenacion ->
            viewModel.agregar(
                Salud(
                    presionSistolica = sis,
                    presionDiastolica = dia,
                    glucosa = glucosa,
                    oxigenacion = oxigenacion
                )
            )
            navController.popBackStack()
        }
    }
}
