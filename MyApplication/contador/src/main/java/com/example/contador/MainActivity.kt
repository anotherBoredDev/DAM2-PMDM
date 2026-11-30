package com.example.contador

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contador.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    /*
    Experimentos
    1. La pantalla se pausa, se para, se destruye, y se vuelve a crear de nuevo.
    2. Se pausa y se para, pero no se destruye al volver a abrir la app, solo se reinicia.
    3. onPause - onStop - onRestart - onStart - onResume
    4. onPause - onStop - onRestart - onStart - onResume
     */

    /*
    Preguntas
    1. Solo en el experimento 1
    2. El valor se pierde excepto que uses rememberSaveable
     */


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("Ciclo-Alejandro", "onCreate")
        setContent {
            PantallaContador()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("Ciclo-Alejandro", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Ciclo-Alejandro", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Ciclo-Alejandro", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Ciclo-Alejandro", "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("Ciclo-Alejandro", "onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Ciclo-Alejandro", "onDestroy")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaContadorPreview() {
    PantallaContador()
}

@Composable
fun PantallaContador() {
    MyApplicationTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                var contador by rememberSaveable { mutableIntStateOf(0) }
                var pulsaciones by rememberSaveable { mutableIntStateOf(0) }

                Log.d("Ciclo-Alejandro", "Se ejecuta PantallContador")

                val orientacionDispositivo = LocalConfiguration.current.orientation

                if (orientacionDispositivo == Configuration.ORIENTATION_PORTRAIT) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Contador de Alejandro G.",
                            style = MaterialTheme.typography.headlineMedium
                        )

                        Text(
                            text = contador.toString(),
                            style = MaterialTheme.typography.displayLarge,
                            color = if (contador < 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    pulsaciones++
                                    contador--
                                }
                            ) {
                                Text("Restar")
                            }

                            Button(
                                onClick = {
                                    pulsaciones++
                                    contador++
                                }
                            ) {
                                Text("Sumar")
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                pulsaciones++
                                contador = 0
                            }
                        ) {
                            Text("Reiniciar")
                        }

                        Text("Pulsaciones de Alejandro G.: $pulsaciones")
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Contador de Alejandro G.",
                            style = MaterialTheme.typography.headlineMedium
                        )

                        Text(
                            text = contador.toString(),
                            style = MaterialTheme.typography.displayLarge,
                            color = if (contador < 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    pulsaciones++
                                    contador--
                                }
                            ) {
                                Text("Restar")
                            }

                            Button(
                                onClick = {
                                    pulsaciones++
                                    contador++
                                }
                            ) {
                                Text("Sumar")
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                pulsaciones++
                                contador = 0
                            }
                        ) {
                            Text("Reiniciar")
                        }

                        Text("Pulsaciones de Alejandro G.: $pulsaciones")
                    }
                }
            }
        }
    }
}