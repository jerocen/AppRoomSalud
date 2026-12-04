package com.example.appsalud.model

import androidx.compose.ui.graphics.Color

enum class EstadoSalud(
    val titulo: String,
    val mensaje: String,
    val color: Color,
    val colorTexto: Color
)
{
    SIN_DATOS(
        "Sin datos",
        "Agrega registros de los últimos días para conocer tu estado.",
        Color(0xFF9E9E9E), Color.White
    ),
    BIEN(
        "Todo bien",
        "Tus indicadores están dentro de lo esperado.",
        Color(0xFF43A047), Color.White
    ),
    ESTABLE(
        "Estable, con precaución",
        "Estás estable, pero algún indicador se aleja un poco de lo ideal.",
        Color(0xFFFFC107), Color.Black
    ),
    CRITICO(
        "Crítico",
        "Uno o más indicadores requieren atención. Conviene consultar a tu médico.",
        Color(0xFFFB8C00), Color.Black
    ),
    PELIGRO(
        "Peligro",
        "Tus indicadores están en niveles de riesgo. Busca atención médica pronto.",
        Color(0xFFD32F2F), Color.White
    )
}

fun Promedio?.estado(): EstadoSalud
{
    if(this == null) return EstadoSalud.SIN_DATOS
    val nivel = maxOf(
        nivelPresion(sistolica, diastolica),
        nivelGlucosa(glucosa),
        nivelOxigenacion(oxigenacion)
    )
    return when (nivel)
    {
        0 -> EstadoSalud.BIEN
        1 -> EstadoSalud.ESTABLE
        2 -> EstadoSalud.CRITICO
        else -> EstadoSalud.PELIGRO
    }
}

private fun nivelPresion(sis: Int, dia: Int): Int = when
{
    sis >= 180 || dia >= 120 || sis < 80 -> 3
    sis >= 140 || dia >= 90 -> 2
    sis >= 120 || dia >= 80 || sis < 90 || dia < 60 -> 1
    else -> 0
}

private fun nivelGlucosa(g: Double): Int = when
{
    g < 54 || g >= 250 -> 3
    g < 70 || g >= 180 -> 2
    g >= 100 -> 1
    else -> 0
}

private fun nivelOxigenacion(o: Int): Int = when
{
    o < 90 -> 3
    o < 92 -> 2
    o < 95 -> 1
    else -> 0
}
