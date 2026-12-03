package com.example.appsalud.repository

import com.example.appsalud.model.Salud
import com.example.appsalud.room.SaludDatabaseDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class SaludRepository @Inject constructor (private val saludDatabaseDao: SaludDatabaseDao)
{
    suspend fun addSalud(crono: Salud) = saludDatabaseDao.insert(crono)
    suspend fun updateSalud(crono: Salud) = saludDatabaseDao.update(crono)
    suspend fun deleteSalud(crono: Salud)=saludDatabaseDao.delete(crono)

    fun getAllSalud(): Flow<List<Salud>> =
        SaludDatabaseDao.getSalud().flowOn(Dispatchers.IO)

    fun getSaludById(id:Long): Flow<Salud> =
        SaludDatabaseDao.getSaludById(id).flowOn(Dispatchers.IO)
}