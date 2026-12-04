package com.example.appsalud.model

import kotlin.math.roundToInt

data class Promedio(
    val sistolica: Int,
    val diastolica: Int,
    val glucosa: Double,
    val oxigenacion: Int
)

fun List<Salud>.promedio(): Promedio?
{
    if(isEmpty()) return null
    return Promedio(
        sistolica = map { it.presionSistolica }.average().roundToInt(),
        diastolica = map { it.presionDiastolica }.average().roundToInt(),
        glucosa = map { it.glucosa }.average(),
        oxigenacion = map { it.oxigenacion }.average().roundToInt()
    )
}