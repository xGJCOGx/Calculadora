package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraApp()
        }
    }
}

@Composable
fun CalculadoraApp() {
    var display by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = display,
            fontSize = 32.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        )

        val botones = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("0", "C", "=", "+")
        )

        botones.forEach { fila ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                fila.forEach { texto ->
                    Button(
                        onClick = {
                            display = manejarEntrada(display, texto)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary, // color del botón
                            contentColor = MaterialTheme.colorScheme.onPrimary   // color del texto
                        ),
                        modifier = Modifier
                            .padding(4.dp)
                            .weight(1f)
                    ) {
                        Text(texto, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}

fun manejarEntrada(display: String, input: String): String {
    return when (input) {
        "C" -> ""
        "=" -> calcularResultado(display)
        else -> display + input
    }
}

fun calcularResultado(expresion: String): String {
    return try {
        val resultado = eval(expresion)
        resultado.toString()
    } catch (e: Exception) {
        "Error"
    }
}

// Evaluador simple (solo operaciones básicas)
fun eval(exp: String): Double {
    val tokens = Regex("([0-9.]+|[+\\-*/])").findAll(exp).map { it.value }.toList()

    var resultado = tokens[0].toDouble()
    var i = 1

    while (i < tokens.size) {
        val operador = tokens[i]
        val numero = tokens[i + 1].toDouble()

        when (operador) {
            "+" -> resultado += numero
            "-" -> resultado -= numero
            "*" -> resultado *= numero
            "/" -> resultado /= numero
        }
        i += 2
    }

    return resultado
}