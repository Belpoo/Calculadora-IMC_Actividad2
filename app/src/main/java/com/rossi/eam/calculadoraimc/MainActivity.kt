package com.rossi.eam.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.rossi.eam.calculadoraimc.ui.theme.CalculadoraIMCTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.FloatingActionButton
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //la lógica de la app no debe ir aquí
        setContent {
            CalculadoraIMCTheme {
                ImcScreen() //Llamamos a la función principal
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//este maneja estado y UI
fun ImcScreen() {

    val  snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var nombre by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var estatura by remember { mutableStateOf("") }
    var imc by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }

    Scaffold(modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        topBar = {
            TopAppBar(
                title = { Text(text = "Calculadora de IMC") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    val pesoNum = peso.toDoubleOrNull()
                    val estaturaNum = estatura.toDoubleOrNull()

                    if (pesoNum == null || estaturaNum == null || estaturaNum == 0.0) {

                        scope.launch {
                            snackbarHostState.showSnackbar("Ingrese datos validos")
                        }

                    } else {
                        val result = pesoNum / (estaturaNum * estaturaNum)
                        imc = "%.2f".format(result)

                        categoria = when {
                            result < 18.5 -> "Bajo de peso"
                            result < 25 -> "Normal"
                            result < 30 -> "Sobrepeso"
                            else -> "Obesidad"
                        }

                        scope.launch {
                            snackbarHostState.showSnackbar("IMC calculado exitosamente")
                        }
                    }
                }
            ) {
                Text("=", fontSize = 24.sp)
            }
        }
    ) { innerPadding ->
        Column (
            modifier = Modifier
                .padding(innerPadding)
                .padding(24.dp) //este es el margen externo de la pantalla
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(32.dp) // Espacio entre formulario y resultado
        ) {

            FormularioImc(
                nombre,
                peso,
                estatura,
                imc,
                categoria,
                { nombre = it },
                { peso = it },
                { estatura = it },
                modifier = Modifier.padding(innerPadding)
            )

            ResultadoImc(nombre, imc, categoria)
        }
    }
}

@Composable
fun FormularioImc(
    nombre: String,
    peso: String,
    estatura: String,
    imc: String,
    categoria: String,
    onNombreChange: (String) -> Unit,
    onPesoChange: (String) -> Unit,
    onEstaturaChange: (String) -> Unit,
    modifier: Modifier = Modifier
){
    Column {

        OutlinedTextField(
            value = nombre,
            onValueChange = onNombreChange,
            label = { Text("Nombre") }
        )

        OutlinedTextField(
            value = peso,
            onValueChange = onPesoChange,
            label = { Text("Peso (kg)") }
        )

        OutlinedTextField(
            value = estatura,
            onValueChange = onEstaturaChange,
            label = { Text("Estatura (m)") }
        )
    }
}

@Composable
fun ResultadoImc(
    nombre: String,
    imc: String,
    categoria: String
) {
    Column {
        Text(text = "Hola, $nombre")
        Text(text = "Tu IMC es: $imc")
        Text(text = "Categoria: $categoria")
    }
}

@Composable
fun BotonCalcularImc(
    onClick: () -> Unit
) {
    FloatingActionButton(
        onClick = onClick
    ) {

        Text(" = ")
}
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraIMCTheme {
        Greeting("Android")
    }
}