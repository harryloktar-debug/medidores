package com.example.medidoresapp.data.repository
import com.example.medidoresapp.data.local.MedicionDao
import com.example.medidoresapp.data.local.MedicionEntity

class MedicionRepository(

    private val dao: MedicionDao

) {

    val listaMediciones =
        dao.obtenerMediciones()

    suspend fun guardar(
        medicion: MedicionEntity
    ) {

        dao.insertar(medicion)
    }
}

