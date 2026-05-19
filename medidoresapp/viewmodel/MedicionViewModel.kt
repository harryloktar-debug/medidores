package com.example.medidoresapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope

import com.example.medidoresapp.data.local.MedicionDatabase
import com.example.medidoresapp.data.local.MedicionEntity
import com.example.medidoresapp.data.repository.MedicionRepository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MedicionViewModel(

    application: Application

) : AndroidViewModel(application) {

    private val dao =
        MedicionDatabase
            .getDatabase(application)
            .medicionDao()

    private val repository =
        MedicionRepository(dao)

    val mediciones =
        repository
            .listaMediciones
            .asLiveData()

    fun guardarMedicion(

        tipo: String,
        valor: String,
        fecha: String

    ) {

        viewModelScope.launch(
            Dispatchers.IO
        ) {

            val medicion =
                MedicionEntity(
                    tipo = tipo,
                    valor = valor,
                    fecha = fecha
                )

            repository.guardar(medicion)
        }
    }
}