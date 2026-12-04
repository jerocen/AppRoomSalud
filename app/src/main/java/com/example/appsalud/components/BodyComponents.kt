package com.example.appsalud.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.appsalud.model.Salud
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

val VerdeSalud = Color(0xFF00FF99)

@Composable
fun MainTitle(title: String)
{
    Text(
        text = title,
        color = Color.White,
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleLarge
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
)
{
    TopAppBar(
        title = { MainTitle(title) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = VerdeSalud),
        navigationIcon = {
            if(onBack != null)
            {
                MainIconButton(Icons.AutoMirrored.Filled.ArrowBack, "Volver", onBack)
            }
        },
        actions = actions
    )
}

@Composable
fun MainTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType = KeyboardType.Text
)
{
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 30.dp)
            .padding(bottom = 15.dp)
    )
}

fun Long.formatearFecha(): String
{
    val formato = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    return formato.format(Date(this))
}

@Composable
fun LineaDato(label: String, valor: String)
{
    Row{
        Text(text = "$label: ", fontWeight = FontWeight.Bold)
        Text(text = valor)
    }
}

@Composable
fun DatosRegistro(registro: Salud)
{
    LineaDato("Presión", "${registro.presionSistolica}/${registro.presionDiastolica} mmHg")
    LineaDato("Diabetes", "${registro.glucosa} mg/dL")
    LineaDato("Oxigenación", "${registro.oxigenacion} %")
    LineaDato("Fecha", registro.fechaRegistro.formatearFecha())
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroCard(registro: Salud, onClick: () -> Unit)
{
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
    {
        Column(modifier = Modifier.padding(16.dp)) {
            DatosRegistro(registro)
        }
    }
}
