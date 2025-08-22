package com.example.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraIMCTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF66BB6A)
                ) {
                    CalculadoraIMCScreen()
                }
            }
        }
    }
}

@Composable
fun CalculadoraIMCScreen() {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var erroPeso by remember { mutableStateOf("") }
    var erroAltura by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Calculadora de IMC",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp),
            color = Color(0xFF4CAF50)
        )
        Image(
            painter = painterResource(id = R.drawable.imc_logo),
            contentDescription = "Logo IMC",
            modifier = Modifier
                .size(150.dp)
                .padding(bottom = 16.dp)
        )


        OutlinedTextField(
            value = peso,
            onValueChange = {
                peso = it.replace(",", ".")
                erroPeso = ""
            },
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth(),
            isError = erroPeso.isNotEmpty(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2E7D32),
                unfocusedBorderColor = Color(0xFF2E7D32),
                cursorColor = Color(0xFF0D47A1)
            )
        )
        if (erroPeso.isNotEmpty()) {
            Text(erroPeso, color = MaterialTheme.colorScheme.error, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = altura,
            onValueChange = {
                altura = it.replace(",", ".")
                erroAltura = ""
            },
            label = { Text("Altura (m)") },
            modifier = Modifier.fillMaxWidth(),
            isError = erroAltura.isNotEmpty(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2E7D32),
                unfocusedBorderColor = Color(0xFF2E7D32),
                cursorColor = Color(0xFF0D47A1)
            )
        )
        if (erroAltura.isNotEmpty()) {
            Text(erroAltura, color = MaterialTheme.colorScheme.error, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))


        Button(
            onClick = {
                val pesoFloat = peso.toFloatOrNull()
                val alturaFloat = altura.toFloatOrNull()

                when {
                    peso.isEmpty() -> erroPeso = "Digite seu peso!"
                    pesoFloat == null -> erroPeso = "Insira um valor numérico (ex: 70.5)"
                    altura.isEmpty() -> erroAltura = "Digite sua altura!"
                    alturaFloat == null -> erroAltura = "Insira um valor numérico (ex: 1.75)"
                    alturaFloat <= 0 -> erroAltura = "Altura inválida!"
                    else -> {
                        val imc = pesoFloat / (alturaFloat * alturaFloat)
                        resultado = "Seu IMC: %.2f\n%s".format(imc, classificarIMC(imc))
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50),
                contentColor = Color.Green
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Calcular IMC", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = resultado,
            fontSize = 25.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF4CAF50)
        )
    }
}

private fun classificarIMC(imc: Float): String {
    return when {
        imc < 18.5 -> "Abaixo do peso"
        imc < 24.9 -> "Peso normal"
        imc < 29.9 -> "Sobrepeso"
        imc < 34.9 -> "Obesidade Grau I"
        imc < 39.9 -> "Obesidade Grau II"
        else -> "Obesidade Grau III"
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCalculadoraIMC() {
    CalculadoraIMCTheme {
        CalculadoraIMCScreen()
    }
}
