package com.example.appsalud.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FloatButton(icon: ImageVector, descripcion: String, onClick: () -> Unit)
{
    FloatingActionButton(
        onClick = onClick,
        shape = CircleShape,
        containerColor = VerdeSalud,
        contentColor = Color.White
    ) {
        Icon(imageVector = icon, contentDescription = descripcion)
    }
}

@Composable
fun MainIconButton(icon: ImageVector, descripcion: String?, onClick: () -> Unit)
{
    IconButton(onClick = onClick)
    {
        Icon(imageVector = icon, contentDescription = descripcion, tint = Color.White)
    }
}

@Composable
fun MainButton(text: String, enabled: Boolean = true, onClick: () -> Unit)
{
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = VerdeSalud,
            contentColor = Color.White
        ),
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .height(56.dp)
    )
    {
        Text(text = text, fontSize = 20.sp)
    }
}