package com.example.miproyectoalexmartinez.Practicas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.miproyectoalexmartinez.components.layouts.PantallaInicial

@Composable
fun MisPaginas(modifier: Modifier){
    val navController = rememberNavController()
    var usua by rememberSaveable(){mutableStateOf(value = "anonimo")}
    var nom by rememberSaveable { mutableStateOf(value = "") }

    NavHost(navController = navController, startDestination = "inicio") {
        composable("inicio") {
            pantallaInicial2(usuario = usua , navController)
        }
        composable("Registro") { backStackEntry ->
            pantallaDetalle1(nombre = nom , navController)
        }
    }
}
@Composable
fun pantallaInicial2(usuario:String, navController: NavController){
    Box(modifier = Modifier.fillMaxSize(),contentAlignment = Alignment.Center){
        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(text = "Bienvenido $usuario", fontSize = 34.sp)
        Button(onClick ={navController.navigate("Registro")}) {
            Text("Registro de usuario")
        }
        }
    }

}
@Composable
fun pantallaDetalle1( nombre: String, navController: NavController){
    Column(modifier = Modifier.fillMaxSize().padding(10.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
        Button(onClick ={navController.navigate("inicio")}) {
        Text("Ir a pantalla de Inicio")
    }
    Text(nombre)
    }
}
@Composable
fun susuario(usu:String, onUserChange:(String) -> Unit){
    TextField(value = usu, onValueChange = {onUserChange(it)}, label = {Text("Usuario")},
        modifier = Modifier.fillMaxWidth(),
        singleLine = true)
}