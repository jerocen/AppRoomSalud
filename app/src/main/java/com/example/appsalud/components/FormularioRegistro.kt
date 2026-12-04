package com.example.appsalud.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.appsalud.model.Salud

@Composable
fun FormularioRegistro(
    inicial: Salud?,
    textoBoton: String,
    modifier: Modifier = Modifier,
    onGuardar: (sistolica: Int, diastolica: Int, glucosa: Double, oxigenacion: Int) -> Unit
)
{
    var presion by remember(inicial?.id)
    {
        mutableStateOf(inicial?.let { "${it.presionSistolica}/${it.presionDiastolica}" } ?: "")
    }
    var glucosa by remember(inicial?.id) { mutableStateOf(inicial?.glucosa?.toString() ?: "") }
    var oxigenacion by remember(inicial?.id) { mutableStateOf(inicial?.oxigenacion?.toString() ?: "") }

    val partes = presion.split("/")
    val sis = partes.getOrNull(0)?.trim()?.toIntOrNull()
    val dia = partes.getOrNull(1)?.trim()?.toIntOrNull()
    val glu = glucosa.replace(',', '.').toDoubleOrNull()
    val oxi = oxigenacion.toIntOrNull()
    val valido = partes.size == 2 && sis != null && dia != null && glu != null &&
            oxi != null && oxi in 0..100

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        MainTextField(presion, { presion = it }, "Presión (ej. 120/80)")
        MainTextField(glucosa, { glucosa = it }, "Diabetes - glucosa (mg/dL)", KeyboardType.Decimal)
        MainTextField(oxigenacion, { oxigenacion = it }, "Oxigenación (%)", KeyboardType.Number)

        Spacer(modifier = Modifier.weight(1f))

        MainButton(text = textoBoton, enabled = valido)
        {
            if(sis != null && dia != null && glu != null && oxi != null)
            {
                onGuardar(sis, dia, glu, oxi)
            }
        }
    }
}