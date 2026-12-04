package com.example.listatareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.MyApplicationTheme

data class Tarea(
    val id: Int,
    val titulo: String,
    val hecha: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaListaTareas()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaListaTareas() {
    // val textos = listOf("Estudiar mucho compose", "Comprar el pan")
    val tareas = remember {
        mutableStateListOf(
            Tarea(1, "Estudiar mucho compose"),
            Tarea(2, "Leer frases de Victor"),
            Tarea(3, "Hacer buceo")
        )
    }

    var mostrarAnadir by remember { mutableStateOf(false) }
    var textoTarea by remember { mutableStateOf("") }
    var siguienteId by remember { mutableIntStateOf(tareas.size + 1) }


    MyApplicationTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Hola") },
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { mostrarAnadir = true }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_add),
                        contentDescription = "Añadir tarea"
                    )
                }
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tareas, key = { it.id }) { tarea ->
                    FilaTarea(tarea)
                }
            }
        }

        if (mostrarAnadir) {
            AlertDialog(
                onDismissRequest = {
                    mostrarAnadir = false
                    textoTarea = ""
                },
                title = { Text("Nueva tarea") },
                text = {
                    OutlinedTextField(
                        value = textoTarea,
                        onValueChange = { textoTarea = it },
                        label = { Text("Descripción de la tarea") },
                        singleLine = true
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            tareas.add(Tarea(siguienteId, textoTarea.trim()))
                            siguienteId++
                            textoTarea = ""
                            mostrarAnadir = false
                        }
                    ) {
                        Text("Añadir")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            textoTarea = ""
                            mostrarAnadir = false
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Preview
@Composable
private fun PantallaListaTareasPreview() {
    PantallaListaTareas()
}

@Composable
private fun FilaTarea(tarea: Tarea, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Text(
            text = tarea.titulo,
            modifier = Modifier.padding(16.dp)
        )
    }
}