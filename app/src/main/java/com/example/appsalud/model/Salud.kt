package com.example.appsalud.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "salud")
data class Salud(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "presion_sistolica")
    val presionSistolica: Int,
    @ColumnInfo(name = "presion_diastolica")
    val presionDiastolica: Int,
    @ColumnInfo("glucosa")
    val glucosa: Double,
    @ColumnInfo("oxigenacion")
    val oxigenacion:Int,
    @ColumnInfo(name = "fecha_registro")
    val fechaRegistro: Long = System.currentTimeMillis()
)

