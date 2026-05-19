


package com.example.medidoresapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed

import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

import androidx.compose.runtime.livedata.observeAsState

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.ui.res.painterResource

import androidx.navigation.NavController

import com.example.medidoresapp.R
import com.example.medidoresapp.data.local.MedicionEntity
import com.example.medidoresapp.viewmodel.MedicionViewModel

@Composable
fun ListaScreen(

    navController: NavController,
    viewModel: MedicionViewModel

) {

    val lista: List<MedicionEntity> by
    viewModel.mediciones.observeAsState(emptyList())

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(

                onClick = {

                    navController.navigate("formulario")
                }

            ) {

                Text("+")
            }
        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .padding(padding)
                .padding(16.dp)

        ) {

            itemsIndexed(lista) { _, item ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .padding(16.dp),

                        verticalAlignment =
                            Alignment.CenterVertically

                    ) {

                        Image(

                            painter = painterResource(

                                id = when (item.tipo.trim().lowercase()) {

                                    "agua",
                                    "water" ->
                                        R.drawable.ic_agua

                                    "luz",
                                    "electricity" ->
                                        R.drawable.ic_luz

                                    "gas" ->
                                        R.drawable.ic_gas

                                    else ->
                                        R.drawable.ic_agua
                                }
                            ),

                            contentDescription = item.tipo,

                            modifier = Modifier
                                .padding(end = 16.dp)
                        )

                        Column {

                            Text(
                                text = "Tipo: ${item.tipo}"
                            )

                            Text(
                                text = "Valor: ${item.valor}"
                            )

                            Text(
                                text = "Fecha: ${item.fecha}"
                            )
                        }
                    }
                }
            }
        }
    }
}