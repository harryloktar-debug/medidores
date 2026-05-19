package com.example.medidoresapp.navigation
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.medidoresapp.ui.FormularioScreen
import com.example.medidoresapp.ui.ListaScreen

import com.example.medidoresapp.viewmodel.MedicionViewModel

@Composable
fun AppNavigation() {

    val navController =
        rememberNavController()

    val viewModel:
            MedicionViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "lista"
    ) {

        composable("lista") {

            ListaScreen(
                navController,
                viewModel
            )
        }

        composable("formulario") {

            FormularioScreen(
                navController,
                viewModel
            )
        }
    }
}