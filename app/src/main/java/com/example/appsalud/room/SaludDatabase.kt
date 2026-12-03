package com.example.appsalud.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.appsalud.model.Salud

@Database(entities = [Salud::class],version=1,exportSchema=false)
abstract class SaludDatabase: RoomDatabase()
{
    abstract fun SaludDao(): SaludDatabaseDao
}