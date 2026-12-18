package com.example.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.navegacion.ui.theme.MyApplicationTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavegacion()
        }
    }
}

@Serializable
data object Inicio : NavKey

@Serializable
data class Mensaje(val texto: String) : NavKey

@Serializable
data object AcercaDe : NavKey

// Coordinador de navegación
@Composable
fun AppNavegacion() {
    val pilaPantallas = rememberNavBackStack(Inicio)

    fun volver() {
        if (pilaPantallas.size > 1) {
            pilaPantallas.removeLastOrNull()
        }
    }

    MyApplicationTheme() {
        NavDisplay(
            backStack = pilaPantallas,
            onBack = { volver() },
            entryProvider = entryProvider {
                entry<Inicio> {
                    PantallaInicio(
                        onVerTexto = { texto ->
                            pilaPantallas.add(Mensaje(texto))
                        }
                    )
                }
                entry<Mensaje> { elementoPila ->
                    PantallaMensaje(
                        mensaje = elementoPila.texto,
                        onVolver = {
                            volver()
                        },
                        onAcerca = {
                            pilaPantallas.add(AcercaDe)
                        }
                    )
                }
                entry<AcercaDe> {
                    PantallaAcerca(
                        onVolver = {
                            volver()
                        }
                    )
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaInicio(onVerTexto: (String) -> Unit) {
    var mensaje by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                modifier = Modifier.background(MaterialTheme.colorScheme.primary),
                title = { Text("Navegación de Alejandro") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = mensaje,
                onValueChange = { mensaje = it },
                placeholder = { Text("Escribe un mensaje") }
            )

            Button(onClick = { onVerTexto(mensaje) }) { Text("Ver mi texto") }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaMensaje(
    mensaje: String,
    onVolver: () -> Unit,
    onAcerca: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Tu mensaje") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_round_arrow_back),
                            contentDescription = "Volver atrás"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Has escrito: $mensaje")
            Button(onClick = onAcerca) { Text("Acerca de") }
            Button(onClick = onVolver) { Text("Atrás") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaAcerca(onVolver: () -> Unit) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Acerca de Alejandro") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_round_arrow_back),
                            contentDescription = "Volver atrás"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = onVolver) { Text("Atrás") }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PantallaInicioPreview() {
    MyApplicationTheme() {
        PantallaInicio(onVerTexto = {})
    }

}

@Preview(showSystemUi = true)
@Composable
private fun PantallaMensajePreview() {
    MyApplicationTheme() {
        PantallaMensaje(mensaje = "Mi mensaje", onVolver = {}, onAcerca = {})
    }

}

@Preview(showSystemUi = true)
@Composable
private fun PantallaAcercaPreview() {
    MyApplicationTheme() {
        PantallaAcerca(onVolver = {})
    }
}