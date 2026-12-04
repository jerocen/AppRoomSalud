package com.example.appsalud.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appsalud.model.Promedio
import com.example.appsalud.model.Salud
import com.example.appsalud.model.promedio
import com.example.appsalud.repository.SaludRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SaludViewModel @Inject constructor(private val repository: SaludRepository) : ViewModel()
{
    val registros: StateFlow<List<Salud>> = repository.getAllSalud()
        .map { lista -> lista.sortedByDescending { it.fechaRegistro } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val promedioGeneral: StateFlow<Promedio?> = registros
        .map { it.promedio() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val promedio15Dias: StateFlow<Promedio?> = registros
        .map { lista ->
            val limite = System.currentTimeMillis() - 15L * 24 * 60 * 60 * 1000
            lista.filter { it.fechaRegistro >= limite }.promedio()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun agregar(salud: Salud) = viewModelScope.launch { repository.addSalud(salud)}
    fun actualizar(salud: Salud) = viewModelScope.launch { repository.updateSalud(salud)}
    fun eliminar(salud: Salud) = viewModelScope.launch { repository.deleteSalud(salud)}
}