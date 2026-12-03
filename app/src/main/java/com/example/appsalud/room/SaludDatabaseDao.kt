package com.example.appsalud.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.appsalud.model.Salud
import kotlinx.coroutines.flow.Flow

@Dao
interface SaludDatabaseDao
{
    @Query("SELECT * FROM salud")
    fun getSalud(): Flow<List<Salud>>

    @Query("SELECT * FROM salud WHERE id= :id")
    fun getSaludById(id:Long): Flow<Salud>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(salud: Salud)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update (salud: Salud)

    @Delete
    suspend fun delete(salud: Salud)
}
