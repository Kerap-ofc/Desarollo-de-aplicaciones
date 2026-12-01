package com.example.miproyectoalexmartinez.Practicas

import android.widget.Space
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import android.util.Patterns
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*

@Composable
/*Esta función almacena y muestra las dos pantallas con NavController y
 guarda las variables para que se puedan pasar entre funciones*/
fun MisPaginas(modifier: Modifier) {
    val navController = rememberNavController()
    var usua by rememberSaveable { mutableStateOf(value = "") }
    var ape by rememberSaveable {mutableStateOf(value = "") }
    var opcionSeleccionada by rememberSaveable { mutableStateOf(value = "") }
    var contra by rememberSaveable {mutableStateOf(value = "") }
    var encendio by rememberSaveable {mutableStateOf(false) }

    /* Las variables para el email*/
    var email by remember { mutableStateOf("") }

    val esValido = remember(email) {
        Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = "inicio") {
        composable("inicio") {
            pantallaInicial2(
                usuario = usua,
                navController = navController)
        }
        composable("Registro") {
            pantallaDetalle1(
                email = email,
                esvali = esValido,
                contra = contra,
                opciosel = opcionSeleccionada,
                apel = ape,
                nombre = usua,
                encen = encendio,
                navController = navController,
                onNombreChange = {usua = it},
                onApeChange = {ape = it},
                onselChange = {opcionSeleccionada = it},
                onPasschange = {contra = it},
                onencenChange = {encendio = it},
                onmailChange = {email = it}


            )
        }
        composable(route = "Informacion"){
            PantallaInformacion(
                email = email,
                esvali = esValido,
                contra = contra,
                opciosel = opcionSeleccionada,
                apel = ape,
                nombre = usua,
                encen = encendio,
                navController = navController
            )
        }
    }
}

@Composable
fun PantallaInformacion(email: String, esvali:Boolean,
                        encen: Boolean, contra: String,
                        opciosel: String, apel: String,
                        nombre: String, navController: NavController){
    Column() {

    }
}
@Composable
fun pantallaInicial2( usuario: String,
                     navController: NavController
    ) {
    Box(modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center) {
        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Bienvenido $usuario", fontSize = 45.sp)
            Spacer(modifier = Modifier.height(40.dp))
            Button(onClick = { navController.navigate("Registro") }) {
                Text("Registro de usuario")
            }
        }
    }

}

@Composable
fun pantallaDetalle1(email: String, esvali:Boolean,encen: Boolean, contra: String, opciosel: String, apel: String, nombre: String, navController: NavController,
                     onNombreChange: (String) -> Unit, onApeChange: (String) -> Unit, onmailChange: (String) -> Unit,
                     onselChange: (String) -> Unit, onPasschange: (String) -> Unit, onencenChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(modifier = Modifier.padding(20.dp), text = "Mi perfil" , fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
        susuario(modifier = Modifier, usu = nombre,
            onUserChange = {onNombreChange(it)})
        Spacer(modifier = Modifier.height(10.dp))
        apelli(modifier = Modifier, usu = apel,
            onUserChange = {onApeChange(it)})
        Spacer(modifier = Modifier.height(10.dp))
        Mypasswordsecreta(pass = contra,
            onPasschange = {onPasschange(it)})
        Spacer(modifier = Modifier.height(10.dp))
        myemail(mail = email , vali = esvali, onUserChange = onmailChange)




        Spacer(modifier = Modifier.height(10.dp))
        MiListaRadioButton7(valo = opciosel, onUserChange = {onselChange(it)})
        Spacer(modifier = Modifier.height(10.dp))
        Switch(valor = encen, onUserChange = {onencenChange(it)} )





        var butonactive by rememberSaveable {mutableStateOf(false)}
        var textacti by rememberSaveable {mutableStateOf(false)}

        if (contra.isNotEmpty() && opciosel.isNotEmpty() && apel.isNotEmpty() && nombre.isNotEmpty() && encen) {
            butonactive = true
        }else{
            butonactive = false
        }
        Button(onClick = { navController.navigate("Informacion"); textacti = true }, enabled = butonactive)
        {
            Text(
                "Registrarse"
            )
        }
        if (textacti){
            Text("¡Felicidades, te has registrado correctamente!", color = Color(0xFF038A00))
        }

    }
}
@Composable
fun myemail(mail: String, vali: Boolean, onUserChange: (String) -> Unit){
    OutlinedTextField(
        value = mail,
        onValueChange = { onUserChange(it)},
        label = { Text("Correo electrónico") },
        isError = mail.isNotEmpty() && !vali,
        supportingText = {
            if (mail.isNotEmpty() && !vali) {
                Text("Introduce un formato de correo válido")
            }
        }
    )
}



@Composable
fun susuario(modifier: Modifier, usu: String, onUserChange: (String) -> Unit) {
    TextField(
        value = usu, onValueChange = { onUserChange(it) },
        label = { Text("Nombre") },
        modifier = modifier.fillMaxWidth(),
        singleLine = true
    )
}
@Composable
fun apelli(modifier: Modifier, usu: String, onUserChange: (String) -> Unit) {
    TextField(
        value = usu, onValueChange = { onUserChange(it) },
        label = { Text("Apellido") },
        modifier = modifier.fillMaxWidth(),
        singleLine = true
    )
}
@Composable
fun RadioButtonComponent6(nombre: String, nombreSeleccionado: String, itemSeleccionado: (String) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        RadioButton(
            selected = nombre == nombreSeleccionado, onClick =
                { itemSeleccionado(nombre) },
            colors = RadioButtonDefaults.colors(
                unselectedColor = Color.Gray,
                selectedColor = Color.Blue
            ))
        Text(nombre)
    }
}
@Composable
fun MiListaRadioButton7( valo: String, onUserChange:(String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) {
        Text("Genero")
        RadioButtonComponent6(
            nombre = "Masculino", nombreSeleccionado = valo
        ) { onUserChange(it)}
        RadioButtonComponent6(
            nombre = "Femenino", nombreSeleccionado =valo
        ) { onUserChange(it)}
    }
}
@Composable
fun Mypasswordsecreta(pass: String, onPasschange: (String) -> Unit){
    var password by rememberSaveable {mutableStateOf(true) }
    TextField(
        modifier = Modifier.padding(top = 10.dp).fillMaxWidth(), value = pass,
        onValueChange = { onPasschange(it) },
        singleLine = true,
        label = { Text("Contraseña") }, keyboardOptions =
            KeyboardOptions(keyboardType = KeyboardType.Password),
        visualTransformation = if (password) PasswordVisualTransformation()
        else VisualTransformation.None,
        trailingIcon = {
            Text(text = if (password) "mostrar" else "ocultar",
                modifier = Modifier.clickable{password = !password}.padding(end = 10.dp),
                color = Color.Red)
        }
    )
}
@Composable
fun Switch(modifier: Modifier = Modifier, valor: Boolean, onUserChange:(Boolean) -> Unit) {
    Box(modifier = Modifier.fillMaxWidth()) {
        Row{
            Switch(
                checked = valor,
                onCheckedChange = { onUserChange(it) },
            )
            Text("Aceptar condiciones de uso ", modifier.padding(start = (10.dp), top = 10.dp))}
    }
}