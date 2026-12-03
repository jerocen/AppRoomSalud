package com.example.appsalud.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appsalud.model.Salud
import com.example.appsalud.repository.SaludRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppSaludViewModel @Inject constructor(private  val repository: SaludRepository): ViewModel()
{
    private val _saludList =
        MutableStateFlow<List<Salud>>(emptyList())
    val saludList = _saludList.asStateFlow()

    init{
        viewModelScope.launch ( Dispatchers.IO){
            repository.getAllSalud().collect{
                    item ->
                if(item.isNullOrEmpty())
                {
                    _saludList.value = emptyList()
                }
                else
                {
                    _saludList.value = item
                }
            }
        }
    }
    fun addSalud(salud: Salud) =
        viewModelScope.launch { repository.addSalud(salud) }
    fun updateSalud(salud:Salud) =
        viewModelScope.launch { repository.updateSalud(salud) }
    fun deleteSalud(salud : Salud)=
        viewModelScope.launch { repository.deleteSalud(salud) }
}
