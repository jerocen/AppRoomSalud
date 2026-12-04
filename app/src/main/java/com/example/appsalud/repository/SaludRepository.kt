package com.example.appsalud.repository

import com.example.appsalud.model.Salud
import com.example.appsalud.room.SaludDatabaseDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class SaludRepository @Inject constructor (private val saludDatabaseDao: SaludDatabaseDao)
{
    suspend fun addSalud(salud: Salud) = saludDatabaseDao.insert(salud)
    suspend fun updateSalud(salud: Salud) = saludDatabaseDao.update(salud)
    suspend fun deleteSalud(salud: Salud)=saludDatabaseDao.delete(salud)

    fun getAllSalud(): Flow<List<Salud>> =
        saludDatabaseDao.getSalud().flowOn(Dispatchers.IO)

    fun getSaludById(id:Long): Flow<Salud> =
        saludDatabaseDao.getSaludById(id).flowOn(Dispatchers.IO)
}