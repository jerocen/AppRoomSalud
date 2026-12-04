package com.example.appsalud.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appsalud.components.DatosRegistro
import com.example.appsalud.components.MainIconButton
import com.example.appsalud.components.MainTopBar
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
                        MainIconButton(Icons.Default.Edit, "Editar")
                        {
                            navController.navigate(Routes.edit(registro.id))
                        }
                        MainIconButton(Icons.Default.Delete, "Eliminar")
                        {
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
            )
            {
                Column(modifier = Modifier.padding(16.dp))
                {
                    DatosRegistro(registro)
                }
            }
        }
    }
}
