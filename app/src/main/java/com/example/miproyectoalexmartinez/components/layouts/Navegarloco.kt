package com.example.miproyectoalexmartinez.components.layouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavegacionSimple(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    // Aplicamos el modificador aquí, por ejemplo en un Box
    Box(modifier = modifier.fillMaxSize()) {
        NavHost(navController = navController, startDestination = "inicio") {
            composable("inicio") {
                PantallaInicio(navController)
            }
            composable("detalle") {
                PantallaDetalle()
            }
        }
    }
}
@Composable
fun PantallaInicio(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pantalla de inicio")
        Button(onClick = { navController.navigate("detalle") }) {
            Text("Ir a detalle")
        }
    }
}
@Composable
fun PantallaDetalle() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Pantalla de detalle")
    }
}