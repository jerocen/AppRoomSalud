package com.example.appsalud.views

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.appsalud.components.FormularioRegistro
import com.example.appsalud.components.MainTopBar
import com.example.appsalud.viewModel.SaludViewModel

@Composable
fun EditView(navController: NavController, viewModel: SaludViewModel, id: Long)
{
    val registros by viewModel.registros.collectAsState()
    val registro = registros.find { it.id == id }

    Scaffold(
        topBar = { MainTopBar("Editar registro", onBack = { navController.popBackStack() }) }
    ) { padding ->
        if(registro != null)
        {
            FormularioRegistro(
                inicial = registro,
                textoBoton = "Modificar",
                modifier = Modifier.padding(padding)
            )
            { sis, dia, glucosa, oxigenacion ->
                viewModel.actualizar(
                    registro.copy(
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
}
