package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.calculator.ui.theme.CalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ){
                    Calculator()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Calculator() {
    val valor1: Double? = 5.0
    val valor2: Double? = 30.0
    val operador: Char = '/'
    var resultado = 0.0

    if (valor1 != null && valor2 != null){
        resultado = when (operador) {
            '+' -> valor1 + valor2
            '-' -> valor1 - valor2
            '*' -> valor1 * valor2
            '/' -> if (valor2 != 0.0) valor1 / valor2 else "Error: Division por zero es imposible"
            else -> "Operador no válido"
        } as Double
    } else {
        "Valores nulos"
    }


    Text(text = "Resultado: $resultado")
}