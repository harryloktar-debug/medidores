package com.example.medidoresapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.ui.res.stringResource

import androidx.navigation.NavController

import com.example.medidoresapp.R
import com.example.medidoresapp.viewmodel.MedicionViewModel

@Composable
fun FormularioScreen(

    navController: NavController,
    viewModel: MedicionViewModel

) {

    var expanded by remember {
        mutableStateOf(false)
    }

    val aguaTexto = stringResource(R.string.agua)

    var tipo by remember {
        mutableStateOf(aguaTexto)
    }

    var valor by remember {
        mutableStateOf("")
    }

    var fecha by remember {
        mutableStateOf("")
    }

    val opciones = listOf(

        stringResource(R.string.agua),

        stringResource(R.string.luz),

        stringResource(R.string.gas)
    )

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(12.dp)

    ) {

        Text(

            text = stringResource(
                R.string.nuevo_registro
            ),

            style =
                MaterialTheme.typography.headlineMedium
        )

        Button(

            onClick = {
                expanded = true
            },

            modifier = Modifier
                .fillMaxWidth()

        ) {

            Text(
                "${stringResource(R.string.tipo)}: $tipo"
            )
        }

        DropdownMenu(

            expanded = expanded,

            onDismissRequest = {
                expanded = false
            }

        ) {

            opciones.forEach { opcion ->

                DropdownMenuItem(

                    text = {
                        Text(opcion)
                    },

                    onClick = {

                        tipo = opcion
                        expanded = false
                    }
                )
            }
        }

        OutlinedTextField(

            value = valor,

            onValueChange = {
                valor = it
            },

            label = {
                Text(
                    stringResource(R.string.valor)
                )
            },

            modifier = Modifier
                .fillMaxWidth()
        )

        OutlinedTextField(

            value = fecha,

            onValueChange = {
                fecha = it
            },

            label = {
                Text(
                    stringResource(R.string.fecha)
                )
            },

            modifier = Modifier
                .fillMaxWidth()
        )

        Button(

            onClick = {

                viewModel.guardarMedicion(

                    tipo,
                    valor,
                    fecha
                )

                navController.popBackStack()
            },

            modifier = Modifier
                .fillMaxWidth()

        ) {

            Text(
                stringResource(R.string.guardar)
            )
        }
    }
}